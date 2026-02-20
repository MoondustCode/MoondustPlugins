package me.Moondust.moondustUtils.commands;

import me.Moondust.moondustAPI.Tools;
import me.Moondust.moondustUtils.MoondustUtils;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class SetHomesCommand implements CommandExecutor, TabCompleter {

    private final MoondustUtils plugin;

    public SetHomesCommand(MoondustUtils plugin) {
        this.plugin = plugin;
    }

    /*
     * Handle the /sethome command.b
     *
     * If the sender is not a player, send an error message and stop processing.
     * If the argument count isn't 0 or 1, send a usage error message and stop processing.
     * If the player's world is null (unloaded), send an error message and stop processing.
     *
     * Initialize variables:
     * - Get the player's PersistentDataContainer.
     * - Declare the String variable homeName.
     * - Assign "home" to homeName if no arguments are provided; otherwise, assign the first argument.
     * - Create a NamespacedKey with the plugin's namespace and the homeName as the key.
     * - Get the player's current location.
     * - Serialize the location (world name, X, Y, Z) into a single string.
     *
     * Check if a home with the given name already exists:
     * - If it does, send an error message and stop processing.
     *
     * Store the serialized location in the PersistentDataContainer using the NamespacedKey.
     * Send a success message to the player.
     * Play a sound effect to confirm setting the home.
     */
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Error >> This command must be executed by a player");
            return true;
        }

        if (args.length != 1 && args.length != 0) {
            player.sendMessage(Tools.toColour("&cError &l>> &cCorrect usage is [/sethome <home name>]"));
            return true;
        }

        if (player.getLocation().getWorld() == null) {
            player.sendMessage(Tools.toColour("&cError &l>> &cCannot set a home in an unloaded world"));
            return true;
        }

        PersistentDataContainer playerPersistentDataContainer = player.getPersistentDataContainer();
        String homeName;
        if (args.length == 0) {
            homeName = "home";
        } else {
            homeName = args[0];
        }
        NamespacedKey namespacedKey = new NamespacedKey(plugin, "home_" + homeName);
        Location playerLocation = player.getLocation();
        String serializedLocation = playerLocation.getWorld().getName() + "," + playerLocation.getX() + "," + playerLocation.getY() + "," + playerLocation.getZ();

        if (playerPersistentDataContainer.has(namespacedKey)) {
            player.sendMessage(Tools.toColour("&cError &l>> &cYou already have a home with name [" + homeName + "]"));
            return true;
        }

        playerPersistentDataContainer.set(namespacedKey, PersistentDataType.STRING, serializedLocation);
        player.sendMessage(Tools.toColour("&aInfo &l>> &aHome with name [" + homeName + "] successfully set"));

        player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
        return true;
    }

    /*
     * Removes the player autofill for the arguments by returning an empty arraylist.
     * So then when the player does tab for the arguments it returns nothing so the player doesn't see that annoying list of players.
     */
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        return new ArrayList<>();
    }
}
