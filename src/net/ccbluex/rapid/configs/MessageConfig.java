package net.ccbluex.rapid.configs;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;

import net.ccbluex.rapid.Rapid;

import java.io.File;
import java.io.IOException;

/**
 * Created by Izuna on 08.04.2016.
 */
public class MessageConfig {

	YamlConfiguration yml;

	public MessageConfig() {
		load();
		defaults();
		save();
	}

	public void load() {
		yml = YamlConfiguration.loadConfiguration(new File("plugins/Rapid/messages.yml"));
	}

	public void save() {
		try{
			yml.save(new File("plugins/Rapid/messages.yml"));
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

	public void defaults() {
		yml.addDefault("join", "&7Du bist {prefix} &7beigetreten!");
		yml.addDefault("alreadyinrapid", "{prefix} Du bist schon in Rapid.");
		yml.addDefault("leave", "&7Du hast {prefix} &7verlassen!");
		yml.addDefault("leavenotinrapid", "{prefix} Du bist garnicht in Rapid.");
		yml.addDefault("DeathFormatKillByOtherPlayer", "&7{Killer} hat {DeathPlayer} gekillt!");
		yml.addDefault("DeathFormatKillByOther", "&7{DeathPlayer} ist gestorben.");
		yml.addDefault("NoPerm", "{prefix} Du hast nicht die benötigten Permissions!");
		yml.addDefault("YouNotPlayer", "{prefix} Du bist kein Spieler.");
		yml.addDefault("SpawnSet", "{prefix} Der Spawnpunkt wurde gesetzt.");
		yml.addDefault("KitSet", "{prefix} Das Kit wurde gespeichert.");
		yml.addDefault("reload", "{prefix} Die Config wurde neugeladen!");
		yml.addDefault("NoSpawn", "{prefix} Es wurde noch kein Spawn gesetzt...");
		yml.addDefault("NotKit", "{prefix} Es exestirt derzeit kein Kit!");
		yml.addDefault("CommandBlock", "{prefix} Du kannst keine Commands ausführen wenn du Rapid spielst.");
		yml.addDefault("DontChangeGameMode", "{prefix} &e&lEy&r, &7Du kannst doch nicht wärendessen du Rapid spielst nicht dein GameMode ändern...");
		yml.options().copyDefaults(true);
	}

	public String getMessage(String key) {
		return ChatColor.translateAlternateColorCodes('&', yml.getString(key).replace("{prefix}", Rapid.prefix));
	}
}