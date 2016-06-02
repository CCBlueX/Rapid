package net.ccbluex.rapid.configs;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import net.ccbluex.rapid.util.Stats;

import java.io.File;
import java.io.IOException;

/**
 * Created by Izuna on 09.04.2016.
 */
public class UserConfig {

	YamlConfiguration yml;

	public UserConfig() {
		load();
		save();
	}

	public YamlConfiguration getConfig() {
		return yml;
	}

	public void load() {
		yml = YamlConfiguration.loadConfiguration(new File("plugins/Rapid/users.yml"));
	}

	public void save() {
		try{
			yml.save(new File("plugins/Rapid/users.yml"));
		}catch (IOException e) {
			e.printStackTrace();
		}
	}

	public Stats getStats(Player p) {
		return new Stats(yml.getInt(p.getUniqueId().toString() + ".kills"), yml.getInt(p.getUniqueId().toString() + ".deaths"));
	}

	public void setStats(Player p, Stats stat) {
		yml.set(p.getUniqueId().toString() + ".kills", stat.getKills());
		yml.set(p.getUniqueId().toString() + ".deaths", stat.getDeaths());
		save();
	}

	public boolean hasStats(Player p) {
		return yml.contains(p.getUniqueId().toString());
	}
}