package net.ccbluex.rapid;

import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import net.ccbluex.rapid.exeptions.NoKitExeption;
import net.ccbluex.rapid.exeptions.NoSpawnExeption;
import net.ccbluex.rapid.util.RapidScoreboard;
import net.ccbluex.rapid.util.Stats;

/**
 * Created by Izuna on 08.04.2016.
 */
public class RapidAPI {

	public void join(Player p) throws NoKitExeption, NoSpawnExeption {
		try{
			Location spawn = Rapid.instance.arenaConfig.getSpawn();
			if(spawn == null)
				throw new NoSpawnExeption();
			
			Rapid.instance.joinloc.put(p.getName(), p.getLocation());
			p.teleport(spawn);
			
			try{
				Rapid.instance.arenaConfig.placeKit(p.getInventory());
			}catch(NullPointerException e) {
				p.teleport(Rapid.instance.joinloc.get(p.getName()));
				throw new NoKitExeption();
			}
			
			p.setHealth(20.0);
			p.setGameMode(GameMode.ADVENTURE);
			p.setMaximumNoDamageTicks(Rapid.instance.config.getConfig().getInt("HitDelayInGame"));
			if(!Rapid.instance.userConfig.hasStats(p))
				Rapid.instance.userConfig.setStats(p, new Stats(0, 0));
			Rapid.instance.players.add(p.getName());
			RapidScoreboard.createScoreboard(p);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	public void leave(Player p) {
		p.setHealth(20.0);
		p.setMaximumNoDamageTicks(Rapid.instance.config.getConfig().getInt("HitDelayOutGame"));
		p.teleport(Rapid.instance.joinloc.get(p.getName()));
		Rapid.instance.joinloc.remove(p.getName());
		Rapid.instance.players.remove(p.getName());
		p.setGameMode(GameMode.SURVIVAL);
		RapidScoreboard.removeScoreboard(p);
	}

	public String getMessage(String key) {
		return Rapid.instance.messageConfig.getMessage(key);
	}
}
