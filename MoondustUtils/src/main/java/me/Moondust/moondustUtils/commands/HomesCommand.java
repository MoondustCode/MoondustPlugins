package me.Moondust.moondustUtils.commands;

import me.Moondust.moondustAPI.Tools;
import me.Moondust.moondustUtils.MoondustUtils;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class HomesCommand implements CommandExecutor, TabCompleter {

    private final MoondustUtils plugin;

    public HomesCommand(MoondustUtils plugin) {
        this.plugin = plugin;
    }

    /*
     * Handle the /home command
     *
     * If the sender is not a player, send an error message and stop processing.
     * If the argument count isn't 0 or 1, send a usage error message and stop processing.
     *
     * Initialize variables:
     * - Declare the String variable homeName.
     * - Assign "home" to homeName if no arguments are provided; otherwise, assign the first argument.
     * - Get the player's PersistentDataContainer.
     * - Create a NamespacedKey with the plugin's namespace and the homeName as the key.
     *
     * If there isn't a home with the given name, send an error message and stop processing.
     * If the serializedLocation is null, send an error message and stop processing.
     *
     * Create a new string[] as the serializedLocation spit by a comma.
     * If the world from that string[] is null, send an error message and stop processing.
     * Convert the string[] into a location and teleport the player there.
     * Send a success message to the player.
     * Play a sound effect to confirm teleporting to the home.
     */
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Error >> This command must be executed by a player");
            return true;
        }

        if (args.length != 1 && args.length != 0) {
            player.sendMessage(Tools.toColour("&cError &l>> &cCorrect usage is [/home <home name>]"));
            return true;
        }

        String homeName;

        if (args.length == 0) {
            homeName = "home";
        } else {
            homeName = args[0];
        }

        PersistentDataContainer playerPersistentDataContainer = player.getPersistentDataContainer();
        NamespacedKey namespacedKey = new NamespacedKey(plugin, "home_" + homeName);

        if (!(playerPersistentDataContainer.has(namespacedKey, PersistentDataType.STRING))) {
            player.sendMessage(Tools.toColour("&cError &l>> &cYou do not have a home with name [" + homeName + "]"));
            return true;
        }
        String serializedLocation = playerPersistentDataContainer.get(namespacedKey, PersistentDataType.STRING);
        if (serializedLocation == null) {
            player.sendMessage(Tools.toColour("&cError &l>> &cLocation null for home with name [" + homeName + "]"));
            return true;
        }

        String[] location = serializedLocation.split(",");
        World world = Bukkit.getWorld(location[0]);

        if (world == null) {
            player.sendMessage(Tools.toColour("&cError &l>> &cWorld is not loaded or has been deleted for home with name [" + homeName + "]"));
            return true;
        }

        double x = Double.parseDouble(location[1]);
        double y = Double.parseDouble(location[2]);
        double z = Double.parseDouble(location[3]);

        Location FullLocation = new Location(world, x, y, z);
        player.teleport(FullLocation);
        player.sendMessage(Tools.toColour("&aInfo &l>> &aTeleported to home with name [" + homeName + "] successfully"));
        player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
        return true;
    }

    /*
     * Removes the player autofill for the arguments by returning an empty arraylist.
     * So then when the player does tab for the arguments it returns nothing so the player doesn't see that annoying list of players.
     */
    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        List<String> homes = new ArrayList<>();
        if (!(sender instanceof Player player)) {
            return new ArrayList<>();
        }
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