package com.nsyhykui.aquacore.managers;

import com.nsyhykui.aquacore.Main;
import org.bukkit.configuration.file.FileConfiguration;

public class ConfigManager {

    private static String language = "en";

    public static void loadConfig(Main plugin) {
        plugin.saveDefaultConfig();
        FileConfiguration config = plugin.getConfig();
        language = config.getString("language", "en");
    }

    public static String getLanguage() {
        return language;
    }
}
