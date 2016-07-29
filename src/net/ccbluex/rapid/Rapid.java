package net.ccbluex.rapid;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import net.ccbluex.rapid.commands.RapidCommand;
import net.ccbluex.rapid.configs.ArenaConfig;
import net.ccbluex.rapid.configs.Config;
import net.ccbluex.rapid.configs.MessageConfig;
import net.ccbluex.rapid.configs.UserConfig;
import net.ccbluex.rapid.listeners.GameListeners;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Created by Izuna on 08.04.2016.
 */
public class Rapid extends JavaPlugin {
	/* OTHER */
	public static Rapid instance;
	public RapidAPI api;
	/* PREFIX */
	public static String prefix = "§7[§cRA§4PID§7]§e";
	/* GAME */
	public ArrayList<String> players = new ArrayList<>();
	/* CONFIGS */
	public Config config;
	public MessageConfig messageConfig;
	public ArenaConfig arenaConfig;
	public UserConfig userConfig;
	/* LOCATIONS */
	public HashMap<String, Location> joinloc = new HashMap<>();

	@Override
	public void onEnable() {
		instance = this;
		/* RapidAPI */
		api = new RapidAPI();
		/* Commands */
		getCommand("rapid").setExecutor(new RapidCommand());
		/* Listeners */
		Bukkit.getPluginManager().registerEvents(new GameListeners(), this);
		/* Configs */
		config = new Config();
		messageConfig = new MessageConfig();
		arenaConfig = new ArenaConfig();
		userConfig = new UserConfig();
		/* tick */
		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override
			public void run() {
				onTick();
			}
		}, 0, 1);
		super.onEnable();
	}

	@Override
	public void onDisable() {
		super.onDisable();
	}

	public void onTick() {
		for(String name : players) {
			Player p = Bukkit.getPlayer(name);
			p.setFoodLevel(20);
		}
	}

	/* RapidAPI */
	public RapidAPI getAPI() {
		return api;
	}
}