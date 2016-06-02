package net.ccbluex.rapid.configs;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;

import java.io.File;
import java.io.IOException;

/**
 * Created by Izuna on 08.04.2016.
 */
public class ArenaConfig {

	YamlConfiguration yml;

	public ArenaConfig() {
		load();
		defaults();
		save();
	}

	public void load() {
		yml = YamlConfiguration.loadConfiguration(new File("plugins/Rapid/arena.yml"));
	}

	public void save() {
		try{
			yml.save(new File("plugins/Rapid/arena.yml"));
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

	public void defaults() {
		yml.addDefault("Inv", "");
		yml.addDefault("Armor", "");
		yml.addDefault("Spawn", "");
		yml.options().copyDefaults(true);
	}

	public void placeKit(PlayerInventory inventory) {
		ItemStack[] cc = inventory.getContents();
		ItemStack[] ca = inventory.getArmorContents();
		for(int i = 0; i < cc.length; i++){
			cc[i] = yml.getItemStack("Inv." + i);
		}

		for(int i = 0; i < ca.length; i++){
			ca[i] = yml.getItemStack("Armor." + i);
		}
		inventory.setContents(cc);
		inventory.setArmorContents(ca);
	}

	public void setKit(PlayerInventory inv) {
		ItemStack[] c = inv.getContents();
		ItemStack[] a = inv.getArmorContents();
		for(int i = 0; i < c.length; i++){
			ItemStack item = c[i];
			if(item != null) {
				ItemMeta itemMeta = item.getItemMeta();
				itemMeta.spigot().setUnbreakable(true);
				item.setItemMeta(itemMeta);
			}
			yml.set("Inv." + i, item);
		}
		
		for(int i = 0; i < a.length; i++) {
			ItemStack item = a[i];
			yml.set("Armor." + i, null);
			if(item != null & item.getType() != Material.AIR) {
				ItemMeta itemMeta = item.getItemMeta();
				itemMeta.spigot().setUnbreakable(true);
				item.setItemMeta(itemMeta);
				yml.set("Armor." + i, item);
			}
		}
		save();
	}

	public void setSpawn(Location loc) {
		yml.set("Spawn", "");
		yml.set("Spawn.x", loc.getX());
		yml.set("Spawn.y", loc.getY());
		yml.set("Spawn.z", loc.getZ());
		yml.set("Spawn.yaw", loc.getYaw());
		yml.set("Spawn.pitch", loc.getPitch());
		yml.set("Spawn.world", loc.getWorld().getName());
		save();
	}

	public Location getSpawn() {
		double x = yml.getDouble("Spawn.x");
		double y = yml.getDouble("Spawn.y");
		double z = yml.getDouble("Spawn.z");
		float yaw = Float.parseFloat(yml.getString("Spawn.yaw"));
		float pitch = Float.parseFloat(yml.getString("Spawn.pitch"));
		String world = yml.getString("Spawn.world");
		return new Location(Bukkit.getWorld(world), x, y, z, yaw, pitch);
	}
}