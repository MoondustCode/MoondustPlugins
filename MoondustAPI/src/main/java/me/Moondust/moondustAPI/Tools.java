package me.Moondust.moondustAPI;

import org.bukkit.ChatColor;
import org.bukkit.plugin.Plugin;

public class Tools {
    public static void runLater(Plugin plugin, Runnable task, Long delayTicks){
        plugin.getServer().getScheduler().runTaskLater(plugin, task, delayTicks);
    }
    public static String toColour(String msg){
        return ChatColor.translateAlternateColorCodes('&', msg);
    }
}
