package me.Moondust.moondustAPI;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class Economy {
    public static void InitPlayerEco(Player p, Plugin plugin, Double startingValue){
        PersistentDataContainer data = p.getPersistentDataContainer();
        NamespacedKey key = new NamespacedKey(plugin, "balance");
        data.set(key, PersistentDataType.DOUBLE, startingValue);
    }
    public static Double getPlayerBal(Player p, Plugin plugin){
        PersistentDataContainer data = p.getPersistentDataContainer();
        NamespacedKey key = new NamespacedKey(plugin, "balance");
        if (data.has(key, PersistentDataType.DOUBLE)){
            return data.get(key, PersistentDataType.DOUBLE);
        }else{
            plugin.getLogger().warning("Error => Player " + p.getName() + " has no economy initialized yet.");
            return null;
        }
    }
    public static void setPlayerBal(Player p, Plugin plugin, Double newValue){
        PersistentDataContainer data = p.getPersistentDataContainer();
        NamespacedKey key = new NamespacedKey(plugin, "balance");
        if (data.has(key, PersistentDataType.DOUBLE)){
            data.set(key, PersistentDataType.DOUBLE, newValue);
        }else{
            plugin.getLogger().warning("Error => Player " + p.getName() + " has no economy initialized yet.");
        }
    }
}
