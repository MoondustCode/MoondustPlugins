package me.Moondust.moondustAPI;

import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;

public class Homes {
    public static void setHome(Plugin plugin, Player player, String homeName) {
        Location playerLocation = player.getLocation();
        if (playerLocation.getWorld() == null) {
            player.sendMessage(Tools.toColour("&cError &l>> &cCannot set a home in an unloaded world"));
            return;
        }

        PersistentDataContainer playerPersistentDataContainer = player.getPersistentDataContainer();
        NamespacedKey namespacedKey = new NamespacedKey(plugin, "home_" + homeName);

        String serializedLocation = playerLocation.getWorld().getName() + "," + playerLocation.getX() + "," + playerLocation.getY() + "," + playerLocation.getZ();

        if (playerPersistentDataContainer.has(namespacedKey)) {
            player.sendMessage(Tools.toColour("&cError &l>> &cYou already have a home with name [" + homeName + "]"));
            return;
        }

        playerPersistentDataContainer.set(namespacedKey, PersistentDataType.STRING, serializedLocation);
        player.sendMessage(Tools.toColour("&aInfo &l>> &aHome with name [" + homeName + "] successfully set"));

        player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
    }
    public static void delHome(Plugin plugin, Player player, String homeName) {
        PersistentDataContainer playerPersistentDataContainer = player.getPersistentDataContainer();
        NamespacedKey namespacedKey = new NamespacedKey(plugin, "home_" + homeName);
        if (!playerPersistentDataContainer.has(namespacedKey)) {
            player.sendMessage(Tools.toColour("&cError &l>> &cYou don't have a home with name [" + homeName + "]"));
            return;
        }

        playerPersistentDataContainer.remove(namespacedKey);
        player.sendMessage(Tools.toColour("&aInfo &l>> &aHome with name [" + homeName + "] successfully removed"));

        player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
    }
    public static List<String> getHomes(Player player) {
        List<String> homes = new ArrayList<>();
        PersistentDataContainer playerPersistentDataContainer = player.getPersistentDataContainer();
        for (NamespacedKey namespacedKey : playerPersistentDataContainer.getKeys()) {
            if (!namespacedKey.getKey().startsWith("home_")) {
                continue;
            }

            if (playerPersistentDataContainer.has(namespacedKey, PersistentDataType.STRING)) {
                homes.add(namespacedKey.getKey());
            }
        }
        for (int i = 0; i < homes.size(); i++) {
            String homeNamesWithPrefix = homes.get(i);
            if (homeNamesWithPrefix.startsWith("home_")) {
                String strippedHomeNames = homeNamesWithPrefix.substring(5);
                homes.set(i, strippedHomeNames);
            }
        }
        return homes;
    }
}
