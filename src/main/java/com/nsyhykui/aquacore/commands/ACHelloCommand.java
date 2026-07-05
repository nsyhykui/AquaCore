package com.nsyhykui.aquacore.commands;

import com.nsyhykui.aquacore.utils.Messages;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ACHelloCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            player.sendMessage(String.format(Messages.get("hello"), player.getName()));
        } else {
            sender.sendMessage("Hello, Console!");
        }
        return true;
    }
}
