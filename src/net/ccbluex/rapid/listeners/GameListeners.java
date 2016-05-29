package net.ccbluex.rapid.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.Sign;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

import net.ccbluex.rapid.Rapid;
import net.ccbluex.rapid.util.RapidScoreboard;
import net.ccbluex.rapid.util.Stats;

/**
 * Created by Izuna on 08.04.2016.
 */
public class GameListeners implements Listener {

	@EventHandler
	public void onPlayerDeath(PlayerDeathEvent e){
		Player p = e.getEntity().getPlayer();
		Player killer = e.getEntity().getKiller();
		if(Rapid.instance.players.contains(p.getName())){
			e.setDeathMessage(null);
			e.setDroppedExp(0);
			e.setKeepInventory(true);
			p.setHealth(20.0);
			p.setVelocity(new Vector(0, 0, 0));
			Rapid.instance.arenaConfig.placeKit(p.getInventory());
			p.teleport(Rapid.instance.arenaConfig.getSpawn());
			/* STATS */
			Stats stats = Rapid.instance.userConfig.getStats(p);
			stats.addDeath();
			Rapid.instance.userConfig.setStats(p, stats);
			RapidScoreboard.updateScoreboard(p);
			if(killer != null) {
				Stats stats2 = Rapid.instance.userConfig.getStats(killer);
				stats2.addKill();
				Rapid.instance.userConfig.setStats(killer, stats2);
				RapidScoreboard.updateScoreboard(killer);
			}

			/* DEATH MESSAGE */
			for(String name : Rapid.instance.players){
				Player pp = Bukkit.getPlayer(name);
				if(killer != null){
					pp.sendMessage(Rapid.instance.getAPI().getMessage("DeathFormatKillByOtherPlayer").replace("{Killer}", killer.getDisplayName()).replace("{DeathPlayer}", p.getDisplayName()));
				}else{
					pp.sendMessage(Rapid.instance.getAPI().getMessage("DeathFormatKillByOther").replace("{DeathPlayer}", p.getDisplayName()));
				}
			}
		}
	}

	@EventHandler
	public void onPlayerGMChange(PlayerGameModeChangeEvent e){
		Player p = e.getPlayer();
		if(Rapid.instance.players.contains(p.getName())){
			p.sendMessage(Rapid.instance.getAPI().getMessage("DontChangeGameMode"));
			e.setCancelled(true);
		}
	}

	@EventHandler
	public void onPlayerPickupItem(PlayerPickupItemEvent e){
		Player p = e.getPlayer();
		if(Rapid.instance.players.contains(p.getName())){
			e.setCancelled(true);
		}
	}

	@EventHandler
	public void onPlayerDropItem(PlayerDropItemEvent e){
		Player p = e.getPlayer();
		if(Rapid.instance.players.contains(p.getName())){
			e.setCancelled(true);
		}
	}

	@EventHandler
	public void onInventoryClick(InventoryClickEvent e){
		HumanEntity humanEntity = e.getWhoClicked();
		if(Rapid.instance.players.contains(humanEntity.getName())){
			e.setCancelled(true);
		}
	}

	@EventHandler
	public void onPlayerInteract(PlayerInteractEvent e){
		Player p = e.getPlayer();
		if(e.getAction() == Action.RIGHT_CLICK_BLOCK){
			Block block = e.getClickedBlock();
			if(block != null){
				if(block.getState() instanceof Sign){
					Sign s = (Sign)block.getState();
					if(s.getLine(0).equalsIgnoreCase("§7[§aRAPID§7]")){
						if(s.getLine(2).equalsIgnoreCase("§e[JOIN]")){
							p.performCommand("rapid join");
						}

						if(s.getLine(2).equalsIgnoreCase("§e[LEAVE]")){
							p.performCommand("rapid leave");
						}
					}
				}
			}
		}
	}

	@EventHandler
	public void onSignChange(SignChangeEvent e){
		if(e.getLine(0).equalsIgnoreCase("[Rapid]")){
			e.setLine(0, "§7[§aRAPID§7]");

			if(e.getLine(1).equalsIgnoreCase("join")){
				e.setLine(1, "");
				e.setLine(2, "§e[JOIN]");
				return;
			}

			if(e.getLine(1).equalsIgnoreCase("leave")){
				e.setLine(1, "");
				e.setLine(2, "§e[LEAVE]");
				return;
			}

			e.getBlock().setType(Material.AIR);
			Location loc = e.getBlock().getLocation();
			World world = loc.getWorld();
			world.dropItem(loc, new ItemStack(Material.SIGN));
		}
	}

	@EventHandler
	public void onPlayerQuit(PlayerQuitEvent e){
		Player p = e.getPlayer();
		if(Rapid.instance.players.contains(p.getName())) {
			p.performCommand("rp leave");
		}
	}
}