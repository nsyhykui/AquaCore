package com.nsyhykui.aquacore.commands;

import com.nsyhykui.aquacore.managers.HomeManager;
import com.nsyhykui.aquacore.utils.Messages;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ACHomeCommand implements CommandExecutor {

    private final HomeManager homeManager;

    public ACHomeCommand(HomeManager homeManager) {
        this.homeManager = homeManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(Messages.get("player_only"));
            return true;
        }

        Player player = (Player) sender;

        if (!homeManager.hasHome(player)) {
            player.sendMessage(Messages.get("home_not_set"));
            return true;
        }

        Location home = homeManager.getHome(player);
        if (home == null || home.getWorld() == null) {
            player.sendMessage(Messages.get("home_invalid"));
            return true;
        }

        player.teleport(home);
        player.sendMessage(Messages.get("home_teleported"));
        return true;
    }
}
