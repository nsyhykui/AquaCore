package com.nsyhykui.aquacore;

import com.nsyhykui.aquacore.commands.ACHelloCommand;
import com.nsyhykui.aquacore.commands.ACHealCommand;
import com.nsyhykui.aquacore.commands.ACFeedCommand;
import com.nsyhykui.aquacore.utils.Messages;
import com.nsyhykui.aquacore.commands.ACSethomeCommand;
import com.nsyhykui.aquacore.commands.ACHomeCommand;
import com.nsyhykui.aquacore.managers.HomeManager;
import com.nsyhykui.aquacore.managers.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        ConfigManager.loadConfig(this);
        Messages.setLanguage(ConfigManager.getLanguage());

        HomeManager homeManager = new HomeManager(this);

        getCommand("acsethome").setExecutor(new ACSethomeCommand(homeManager));
        getCommand("achome").setExecutor(new ACHomeCommand(homeManager));
        getCommand("achello").setExecutor(new ACHelloCommand());
        getCommand("acheal").setExecutor(new ACHealCommand());
        getCommand("acfeed").setExecutor(new ACFeedCommand());

        getLogger().info(Messages.get("enabled"));
    }

    @Override
    public void onDisable() {
        getLogger().info(Messages.get("disabled"));
    }
}
