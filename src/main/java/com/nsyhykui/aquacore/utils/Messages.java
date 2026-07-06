package com.nsyhykui.aquacore.utils;

import org.bukkit.ChatColor;

public class Messages {

    private static String lang = "en";

    public static void setLanguage(String language) {
        lang = language;
    }

    public static String get(String key) {
        if (lang.equalsIgnoreCase("zh_cn")) {
            return getChinese(key);
        }
        return getEnglish(key);
    }

    private static String getEnglish(String key) {
        switch (key) {
            case "hello": return ChatColor.GREEN + "Hello, %s!";
            case "heal": return ChatColor.GREEN + "You have been healed!";
            case "feed": return ChatColor.GREEN + "You have been fed!";
            case "player_only": return ChatColor.RED + "Only players can use this command!";
            case "enabled": return ChatColor.GREEN + "AquaCore has been loaded!";
            case "disabled": return ChatColor.RED + "AquaCore has been unloaded!";
            case "home_set": return ChatColor.GREEN + "Home has been set!";
            case "home_not_set": return ChatColor.RED + "You haven't set a home yet!";
            case "home_invalid": return ChatColor.RED + "Your home location is invalid!";
            case "home_teleported": return ChatColor.GREEN + "You have been teleported to your home!";
            case "rail_start": return ChatColor.GREEN + "Rail building started! Direction: %s, Template: %s";
            case "rail_stop": return ChatColor.GREEN + "Rail building stopped!";
            case "rail_already": return ChatColor.RED + "Rail building is already running!";
            case "rail_not_running": return ChatColor.RED + "Rail building is not running!";
            case "rail_no_permission": return ChatColor.RED + "Only players can use this command!";
            case "rail_invalid_direction": return ChatColor.RED + "Invalid direction! Use: forward, up, down, left, right, side";
            case "rail_invalid_template": return ChatColor.RED + "Template not found: %s";
            case "rail_template_switched": return ChatColor.GREEN + "Switched to template: %s";
            case "rail_current_template": return ChatColor.GOLD + "Current template: %s";
            case "rail_status": return ChatColor.GOLD + "=== Rail Status ===";
            case "rail_status_running": return ChatColor.GREEN + "Running";
            case "rail_status_stopped": return ChatColor.RED + "Stopped";
            case "rail_status_template": return ChatColor.GRAY + "Template: %s";
            case "rail_status_blocks": return ChatColor.GRAY + "Placed: %d blocks";
            case "rail_help_title": return ChatColor.GOLD + "=== Rail Commands ===";
            case "rail_help_start": return ChatColor.GRAY + "/rail start [direction] [template]";
            case "rail_help_stop": return ChatColor.GRAY + "/rail stop";
            case "rail_help_template": return ChatColor.GRAY + "/rail template [name]";
            case "rail_help_status": return ChatColor.GRAY + "/rail status";
            case "rail_help_station": return ChatColor.GRAY + "/rail station <name> [template] - Create a station";
            case "rail_help_directions": return ChatColor.GRAY + "Directions: forward, up, down, left, right, side";
            case "rail_station_usage": return ChatColor.YELLOW + "Usage: /rail station <name> [template]";
            case "rail_station_created": return ChatColor.GREEN + "Station '%s' created!";
            default: return "Unknown message key: " + key;
        }
    }

    private static String getChinese(String key) {
        switch (key) {
            case "hello": return ChatColor.GREEN + "你好，%s！";
            case "heal": return ChatColor.GREEN + "你已回满生命和饱食度！";
            case "feed": return ChatColor.GREEN + "你已回满饱食度！";
            case "player_only": return ChatColor.RED + "只有玩家才能使用这个命令！";
            case "enabled": return ChatColor.GREEN + "AquaCore 已加载！";
            case "disabled": return ChatColor.RED + "AquaCore 已卸载！";
            case "home_set": return ChatColor.GREEN + "家已设置！";
            case "home_not_set": return ChatColor.RED + "你还没有设置家！";
            case "home_invalid": return ChatColor.RED + "家的位置无效！";
            case "home_teleported": return ChatColor.GREEN + "你已传送到家！";
           case "rail_start": return ChatColor.GREEN + "铺路已开始！方向: %s，模板: %s";
            case "rail_stop": return ChatColor.GREEN + "铺路已停止！";
            case "rail_already": return ChatColor.RED + "铺路已在进行中！";
            case "rail_not_running": return ChatColor.RED + "铺路未开始！";
            case "rail_no_permission": return ChatColor.RED + "只有玩家才能使用此命令！";
            case "rail_invalid_direction": return ChatColor.RED + "无效方向！可用: forward, up, down, left, right, side";
            case "rail_invalid_template": return ChatColor.RED + "模板不存在: %s";
            case "rail_template_switched": return ChatColor.GREEN + "已切换到模板: %s";
            case "rail_current_template": return ChatColor.GOLD + "当前模板: %s";
            case "rail_status": return ChatColor.GOLD + "=== 铺路状态 ===";
            case "rail_status_running": return ChatColor.GREEN + "运行中";
            case "rail_status_stopped": return ChatColor.RED + "已停止";
            case "rail_status_template": return ChatColor.GRAY + "模板: %s";
            case "rail_status_blocks": return ChatColor.GRAY + "已铺: %d 格";
            case "rail_help_title": return ChatColor.GOLD + "=== Rail 命令 ===";
            case "rail_help_start": return ChatColor.GRAY + "/rail start [方向] [模板]";
            case "rail_help_stop": return ChatColor.GRAY + "/rail stop";
            case "rail_help_template": return ChatColor.GRAY + "/rail template [名称]";
            case "rail_help_status": return ChatColor.GRAY + "/rail status";
            case "rail_help_station": return ChatColor.GRAY + "/rail station <名称> [模板] - 创建中转站";
            case "rail_help_directions": return ChatColor.GRAY + "方向: forward, up, down, left, right, side";
            case "rail_station_usage": return ChatColor.YELLOW + "用法: /rail station <名称> [模板]";
            case "rail_station_created": return ChatColor.GREEN + "中转站 '%s' 已创建！";
            default: return "未知消息键: " + key;
        }
    }
}
