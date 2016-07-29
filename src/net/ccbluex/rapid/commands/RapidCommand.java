package net.ccbluex.rapid.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.ccbluex.rapid.Rapid;
import net.ccbluex.rapid.exeptions.NoKitExeption;
import net.ccbluex.rapid.exeptions.NoSpawnExeption;

/**
 * Created by Izuna on 08.04.2016.
 */
public class RapidCommand implements CommandExecutor {
	
	private String[] commands = new String[]{
			"/rapid join",
			"/rapid leave",
			"/rapid setspawn",
			"/rapid setkit",
			"/rapid reload"};
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(sender instanceof Player) {
			Player p = (Player)sender;
			if(args.length == 0)
				sendCommandMenu(p);
			else{
				if(args[0].equalsIgnoreCase("join")){
					try{
						if(!Rapid.instance.players.contains(p.getName())) {
							Rapid.instance.getAPI().join(p);
							p.sendMessage(Rapid.instance.getAPI().getMessage("join"));
						}else
							p.sendMessage(Rapid.instance.getAPI().getMessage("alreadyinrapid"));
					}catch(NoKitExeption e){
						p.sendMessage(Rapid.instance.getAPI().getMessage("NoKit"));
					}catch(NoSpawnExeption e){
						p.sendMessage(Rapid.instance.getAPI().getMessage("NoSpawn"));
					}catch (Exception e){
						e.printStackTrace();
					}
					return true;
				}
				
				if(args[0].equalsIgnoreCase("leave")){
					if(Rapid.instance.players.contains(p.getName())) {
						Rapid.instance.getAPI().leave(p);
						p.sendMessage(Rapid.instance.getAPI().getMessage("leave"));
					}else
						p.sendMessage(Rapid.instance.getAPI().getMessage("leavenotinrapid"));
					return true;
				}
				
				if(args[0].equalsIgnoreCase("setkit")){
					if(p.hasPermission("Rapid.admin")) {
						Rapid.instance.arenaConfig.setKit(p.getInventory());
						p.sendMessage(Rapid.instance.getAPI().getMessage("KitSet"));
					}else
						p.sendMessage(Rapid.instance.getAPI().getMessage("NoPerm"));
					return true;
				}
				
				if(args[0].equalsIgnoreCase("setspawn")){
					if(p.hasPermission("Rapid.admin")) {
						Rapid.instance.arenaConfig.setSpawn(p.getLocation());
						p.sendMessage(Rapid.instance.getAPI().getMessage("SpawnSet"));
					}else
						p.sendMessage(Rapid.instance.getAPI().getMessage("NoPerm"));
					return true;
				}
				
				if(args[0].equalsIgnoreCase("reload")){
					if(p.hasPermission("Rapid.admin")) {
						Rapid.instance.config.load();
						Rapid.instance.messageConfig.load();
						Rapid.instance.arenaConfig.load();
						p.sendMessage(Rapid.instance.getAPI().getMessage("reload"));
					}else
						p.sendMessage(Rapid.instance.getAPI().getMessage("NoPerm"));
					return true;
				}
				
				sendCommandMenu(p);
			}
		}else
			sender.sendMessage(Rapid.instance.getAPI().getMessage("YouNotPlayer"));
		return true;
	}

	private void sendCommandMenu(Player p) {
		p.sendMessage(Rapid.prefix + "— Commands —");
		for(String cmd : commands)
			p.sendMessage("§7> " + cmd);
	}
}