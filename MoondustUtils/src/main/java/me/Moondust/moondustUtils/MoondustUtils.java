package me.Moondust.moondustUtils;

import me.Moondust.moondustUtils.listeners.PlayerJoinAndQuitListener;
import org.bukkit.command.defaults.HelpCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class MoondustUtils extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new PlayerJoinAndQuitListener(this), this);
        RegisterCommands.registerCommandsTo(this);
        getLogger().info("Successfully Enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("Successfully Disabled");
    }
}
