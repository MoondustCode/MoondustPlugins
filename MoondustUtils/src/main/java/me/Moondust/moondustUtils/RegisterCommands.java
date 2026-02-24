package me.Moondust.moondustUtils;

import me.Moondust.moondustUtils.commands.*;
import org.bukkit.plugin.java.JavaPlugin;

public class RegisterCommands {
    public static void registerCommandsTo(JavaPlugin plugin){
        plugin.getCommand("sethome").setExecutor(new SetHomesCommand((MoondustUtils) plugin));
        plugin.getCommand("sethome").setTabCompleter(new SetHomesCommand((MoondustUtils) plugin));

        plugin.getCommand("delhome").setExecutor(new DelHomeCommand((MoondustUtils) plugin));
        plugin.getCommand("delhome").setTabCompleter(new DelHomeCommand((MoondustUtils) plugin));

        plugin.getCommand("home").setExecutor(new HomeCommand((MoondustUtils) plugin));
        plugin.getCommand("home").setTabCompleter(new HomeCommand((MoondustUtils) plugin));

        plugin.getCommand("bal").setExecutor(new BalCommand((MoondustUtils) plugin));
        plugin.getCommand("bal").setTabCompleter(new BalCommand((MoondustUtils) plugin));

        plugin.getCommand("heal").setExecutor(new HealCommand());
        plugin.getCommand("heal").setTabCompleter(new HealCommand());

        plugin.getCommand("feed").setExecutor(new FeedCommand());
        plugin.getCommand("feed").setTabCompleter(new FeedCommand());

        plugin.getCommand("gmc").setExecutor(new GmcCommand());
        plugin.getCommand("gmc").setTabCompleter(new GmcCommand());
    }
}
