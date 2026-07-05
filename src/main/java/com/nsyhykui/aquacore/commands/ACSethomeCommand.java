package com.nsyhykui.aquacore.commands;

import com.nsyhykui.aquacore.managers.HomeManager;
import com.nsyhykui.aquacore.utils.Messages;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ACSethomeCommand implements CommandExecutor {

    private final HomeManager homeManager;

    public ACSethomeCommand(HomeManager homeManager) {
        this.homeManager = homeManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(Messages.get("player_only"));
            return true;
        }

        Player player = (Player) sender;
        homeManager.saveHome(player, player.getLocation());
        player.sendMessage(Messages.get("home_set"));
        return true;
    }
}
