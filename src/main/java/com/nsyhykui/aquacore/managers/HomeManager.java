package com.nsyhykui.aquacore.managers;

import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.UUID;

public class HomeManager {

    private final File file;
    private final FileConfiguration config;

    public HomeManager(JavaPlugin plugin) {
        file = new File(plugin.getDataFolder(), "homes.yml");
        if (!file.exists()) {
            plugin.saveResource("homes.yml", false);
        }
        config = YamlConfiguration.loadConfiguration(file);
    }

    public void saveHome(Player player, Location location) {
        UUID uuid = player.getUniqueId();
        config.set(uuid + ".world", location.getWorld().getName());
        config.set(uuid + ".x", location.getX());
        config.set(uuid + ".y", location.getY());
        config.set(uuid + ".z", location.getZ());
        config.set(uuid + ".yaw", location.getYaw());
        config.set(uuid + ".pitch", location.getPitch());
        save();
    }

    public Location getHome(Player player) {
        UUID uuid = player.getUniqueId();
        if (!config.contains(uuid + ".world")) {
            return null;
        }
        String worldName = config.getString(uuid + ".world");
        double x = config.getDouble(uuid + ".x");
        double y = config.getDouble(uuid + ".y");
        double z = config.getDouble(uuid + ".z");
        float yaw = (float) config.getDouble(uuid + ".yaw");
        float pitch = (float) config.getDouble(uuid + ".pitch");
        return new Location(
            player.getServer().getWorld(worldName),
            x, y, z, yaw, pitch
        );
    }

    public boolean hasHome(Player player) {
        return config.contains(player.getUniqueId() + ".world");
    }

    public void deleteHome(Player player) {
        config.set(player.getUniqueId().toString(), null);
        save();
    }

    private void save() {
        try {
            config.save(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
