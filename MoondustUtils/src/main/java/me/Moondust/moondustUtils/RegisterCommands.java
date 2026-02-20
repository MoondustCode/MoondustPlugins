package me.Moondust.moondustUtils;

import me.Moondust.moondustUtils.commands.BalCommand;
import me.Moondust.moondustUtils.commands.DelHomeCommand;
import me.Moondust.moondustUtils.commands.HomesCommand;
import me.Moondust.moondustUtils.commands.SetHomesCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public class RegisterCommands {
    public static void registerCommandsTo(JavaPlugin plugin){
        try {
            Objects.requireNonNull(plugin.getCommand("sethome")).setExecutor(new SetHomesCommand((MoondustUtils) plugin));
            Objects.requireNonNull(plugin.getCommand("sethome")).setTabCompleter(new SetHomesCommand((MoondustUtils) plugin));
        } catch (NullPointerException e) {
            plugin.getLogger().severe("Error >> [sethome] command not found");
        }

        try {
            Objects.requireNonNull(plugin.getCommand("home")).setExecutor(new HomesCommand((MoondustUtils) plugin));
            Objects.requireNonNull(plugin.getCommand("home")).setTabCompleter(new HomesCommand((MoondustUtils) plugin));
        } catch (NullPointerException e) {
            plugin.getLogger().severe("Error >> [home] command not found");
        }

        try {
            Objects.requireNonNull(plugin.getCommand("bal")).setExecutor(new BalCommand((MoondustUtils) plugin));
            Objects.requireNonNull(plugin.getCommand("bal")).setExecutor(new BalCommand((MoondustUtils) plugin));
        } catch (NullPointerException e) {
            plugin.getLogger().severe("Error >> [bal] command not found");
        }

        try {
            Objects.requireNonNull(plugin.getCommand("delhome")).setExecutor(new DelHomeCommand((MoondustUtils) plugin));
            Objects.requireNonNull(plugin.getCommand("delhome")).setTabCompleter(new DelHomeCommand((MoondustUtils) plugin));
        } catch (NullPointerException e) {
            plugin.getLogger().severe("Error >> [delhome] command not found");
        }
    }
}
