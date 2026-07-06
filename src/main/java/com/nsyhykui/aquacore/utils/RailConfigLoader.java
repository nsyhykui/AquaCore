package com.nsyhykui.aquacore.utils;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RailConfigLoader {

    private final JavaPlugin plugin;
    private FileConfiguration railConfig;
    private FileConfiguration templateConfig;
    private FileConfiguration stationConfig;

    public RailConfigLoader(JavaPlugin plugin) {
        this.plugin = plugin;
        loadConfigs();
    }

    public void loadConfigs() {
        File railDir = new File(plugin.getDataFolder(), "rail");
        if (!railDir.exists()) railDir.mkdirs();

        File configFile = new File(railDir, "config.yml");
        if (!configFile.exists()) plugin.saveResource("rail/config.yml", false);
        railConfig = YamlConfiguration.loadConfiguration(configFile);

        File templateFile = new File(railDir, "templates.yml");
        if (!templateFile.exists()) plugin.saveResource("rail/templates.yml", false);
        templateConfig = YamlConfiguration.loadConfiguration(templateFile);

        File stationFile = new File(railDir, "stations.yml");
        if (!stationFile.exists()) plugin.saveResource("rail/stations.yml", false);
        stationConfig = YamlConfiguration.loadConfiguration(stationFile);
    }

    public String getDefaultTemplate() {
        return railConfig.getString("default-template", "default");
    }

    public int getCheckInterval() {
        return railConfig.getInt("check-interval", 2);
    }

    public boolean templateExists(String name) {
        return templateConfig.contains("templates." + name);
    }

    public String getRailType(String templateName, String direction) {
        String path = "templates." + templateName + "." + direction + ".rail";
        if (templateConfig.contains(path)) {
            return templateConfig.getString(path);
        }
        return templateConfig.getString("templates." + templateName + ".rail", "RAIL");
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> getDecorations(String templateName, String direction) {
        String path = "templates." + templateName + "." + direction + ".decorations";
        if (!templateConfig.contains(path)) {
            path = "templates." + templateName + ".decorations." + direction;
        }
        if (!templateConfig.contains(path)) {
            return new ArrayList<>();
        }
        return (List<Map<String, Object>>) templateConfig.getList(path);
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> getStationLayout(String name) {
        String path = "stations." + name + ".layout";
        if (!stationConfig.contains(path)) {
            path = "stations." + getDefaultStation() + ".layout";
        }
        if (!stationConfig.contains(path)) {
            return new ArrayList<>();
        }
        return (List<Map<String, Object>>) stationConfig.getList(path);
    }

    public String getDefaultStation() {
        return stationConfig.getString("default-station", "default");
    }
}
