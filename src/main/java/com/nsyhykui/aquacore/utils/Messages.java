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
            default: return "未知消息键: " + key;
        }
    }
}
