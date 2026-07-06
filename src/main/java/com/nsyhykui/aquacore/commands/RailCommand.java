package com.nsyhykui.aquacore.commands;

import com.nsyhykui.aquacore.managers.RailManager;
import com.nsyhykui.aquacore.utils.Messages;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RailCommand implements CommandExecutor {

    private final RailManager manager;

    public RailCommand(RailManager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(Messages.get("rail_no_permission"));
            return true;
        }

        Player p = (Player) sender;

        if (args.length == 0) {
            sendHelp(p);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "start":
                handleStart(p, args);
                break;
            case "stop":
                handleStop(p);
                break;
            case "template":
                handleTemplate(p, args);
                break;
            case "status":
                handleStatus(p);
                break;
            case "station":
                handleStation(p, args);
                break;
            default:
                sendHelp(p);
                break;
        }
        return true;
    }

    private void handleStart(Player p, String[] args) {
        if (manager.isRunning(p)) {
            p.sendMessage(Messages.get("rail_already"));
            return;
        }

        String dir = "forward";
        String tmpl = manager.getCurrentTemplate(p);

        if (args.length > 1) dir = args[1].toLowerCase();
        if (args.length > 2) tmpl = args[2].toLowerCase();

        if (!isValidDir(dir)) {
            p.sendMessage(Messages.get("rail_invalid_direction"));
            return;
        }

        if (!manager.templateExists(tmpl)) {
            p.sendMessage(String.format(Messages.get("rail_invalid_template"), tmpl));
            return;
        }

        manager.start(p, dir, tmpl);
        p.sendMessage(String.format(Messages.get("rail_start"), dir, tmpl));
    }

    private void handleStop(Player p) {
        if (!manager.isRunning(p)) {
            p.sendMessage(Messages.get("rail_not_running"));
            return;
        }
        manager.stop(p);
        p.sendMessage(Messages.get("rail_stop"));
    }

    private void handleTemplate(Player p, String[] args) {
        if (args.length < 2) {
            p.sendMessage(String.format(Messages.get("rail_current_template"), manager.getCurrentTemplate(p)));
            return;
        }
        String name = args[1].toLowerCase();
        if (manager.setTemplate(p, name)) {
            p.sendMessage(String.format(Messages.get("rail_template_switched"), name));
        } else {
            p.sendMessage(String.format(Messages.get("rail_invalid_template"), name));
        }
    }

    private void handleStatus(Player p) {
        p.sendMessage(Messages.get("rail_status"));
        String status = manager.isRunning(p) ? Messages.get("rail_status_running") : Messages.get("rail_status_stopped");
        p.sendMessage(ChatColor.GRAY + "Status: " + status);
        p.sendMessage(String.format(Messages.get("rail_status_template"), manager.getCurrentTemplate(p)));
        p.sendMessage(String.format(Messages.get("rail_status_blocks"), manager.getBlockCount(p)));
    }

    private void handleStation(Player p, String[] args) {
        if (args.length < 2) {
            p.sendMessage(Messages.get("rail_station_usage"));
            return;
        }

        String name = args[1];
        String template = "default";
        if (args.length > 2) {
            template = args[2].toLowerCase();
        }

        Location center = p.getLocation().getBlock().getLocation();
        World world = p.getWorld();
        if (world == null) return;

        manager.createStation(world, center, p, template);
        p.sendMessage(String.format(Messages.get("rail_station_created"), name));
    }

    private void sendHelp(Player p) {
        p.sendMessage(Messages.get("rail_help_title"));
        p.sendMessage(Messages.get("rail_help_start"));
        p.sendMessage(Messages.get("rail_help_stop"));
        p.sendMessage(Messages.get("rail_help_template"));
        p.sendMessage(Messages.get("rail_help_status"));
        p.sendMessage(Messages.get("rail_help_station"));
        p.sendMessage(Messages.get("rail_help_directions"));
    }

    private boolean isValidDir(String d) {
        return d.equals("forward") || d.equals("up") || d.equals("down") ||
               d.equals("left") || d.equals("right") || d.equals("side");
    }
}
