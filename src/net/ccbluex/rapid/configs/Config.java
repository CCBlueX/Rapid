package net.ccbluex.rapid.configs;

import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

/**
 * Created by Izuna on 08.04.2016.
 */
public class Config {

	YamlConfiguration yml;

	public Config() {
		load();
		defaults();
		save();
	}

	public YamlConfiguration getConfig() {
		return yml;
	}

	public void load() {
		yml = YamlConfiguration.loadConfiguration(new File("plugins/Rapid/config.yml"));
	}

	public void save() {
		try {
			yml.save(new File("plugins/Rapid/config.yml"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void defaults() {
		yml.addDefault("HitDelayInGame", 0);
		yml.addDefault("HitDelayOutGame", 7);
		yml.addDefault("RespawnCounter", "");
		  yml.addDefault("RespawnCounter.enable", true);
		yml.options().copyDefaults(true);
	}
}