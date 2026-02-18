package me.Moondust.moondustAPI;

import org.bukkit.plugin.java.JavaPlugin;

public final class MoondustAPI extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("MoondustAPI enabled!");

        getServer().getPluginManager().registerEvents(new InventoryListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("MoondustAPI disabled!");
    }

}
