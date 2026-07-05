package com.nsyhykui.aquacore.commands;

import com.nsyhykui.aquacore.utils.Messages;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ACFeedCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            player.setFoodLevel(20);
            player.sendMessage(Messages.get("feed"));
        } else {
            sender.sendMessage(Messages.get("player_only"));
        }
        return true;
    }
}
