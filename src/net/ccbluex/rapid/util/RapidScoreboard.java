package net.ccbluex.rapid.util;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;

import net.ccbluex.rapid.Rapid;

/**
 * Created by Izuna on 09.04.2016.
 */
public class RapidScoreboard {

	public static void createScoreboard(Player p) {
		updateScoreboard(p);
	}

	public static void removeScoreboard(Player p) {
		p.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
	}

	public static void updateScoreboard(Player p) {
		Stats stats = Rapid.instance.userConfig.getStats(p);
		int kills = stats.getKills();
		int deaths = stats.getDeaths();
		double kd = stats.getKD();

		Scoreboard s = Bukkit.getScoreboardManager().getNewScoreboard();
		Objective obj = s.registerNewObjective("RAPID", "RAPID");
		obj.setDisplayName(Rapid.prefix);
		obj.setDisplaySlot(DisplaySlot.SIDEBAR);
		Score Kills = obj.getScore("§7Kills: " + kills);
		Kills.setScore(2);
		Score Deaths = obj.getScore("§7Deaths: " + deaths);
		Deaths.setScore(1);
		Score KD = obj.getScore("§7K/D: " + kd);
		KD.setScore(0);
		p.setScoreboard(s);
	}
}