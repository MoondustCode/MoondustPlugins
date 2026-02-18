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

    /**
    Checks if the sender is a Player then gets the PersistentDataContainer of the player and assigned it to a variable called data.
    Then if the arguments length is equal to 1 it sets the homeName String as that argument.
    Then it creates a new namespacedKey called key with the value of homeName.
    Then it gets the location of the player and checks if the world is not null.
    Then it serializes the player location into a string with a comma in between each value.
    Then checks if there is a home already called the specified argument and if not it sets the value to the serialized Location
    And if there isn't a provided argument it defaults the homeName String to home.
    Then checks if there isn't a home called "home" then it sets a new home called "home" to where the player is standing.
     */
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player p){
            PersistentDataContainer data = p.getPersistentDataContainer();

            if (args.length == 1){
                String homeName = args[0];
                NamespacedKey key = new NamespacedKey(plugin, homeName);
                Location loc = p.getLocation();
                if (loc.getWorld() == null){
                    p.sendMessage(Tools.toColour("&cError => Cannot set a home in an unloaded world"));
                }
                String serializedLoc = loc.getWorld().getName() + "," + loc.getX() + "," + loc.getY() + "," + loc.getZ();
                if (data.has(key)){
                    p.sendMessage(Tools.toColour("&cError => You already have a home with name [" + homeName + "]"));
                    p.playSound(p, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
                }else{
                    data.set(key, PersistentDataType.STRING, serializedLoc);
                    p.sendMessage(Tools.toColour("&bInfo => Home with name [" + homeName + "] successfully set"));
                    p.playSound(p, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
                }
            }else if (args.length == 0){
                String homeName = "home";
                NamespacedKey key = new NamespacedKey(plugin, homeName);
                Location loc = p.getLocation();
                if (loc.getWorld() == null){
                    p.sendMessage(Tools.toColour("&cError => Cannot set a home in an unloaded world"));
                }
                String serializedLoc = loc.getWorld().getName() + "," + loc.getX() + "," + loc.getY() + "," + loc.getZ();
                if (data.has(key)){
                    p.sendMessage(Tools.toColour("&cError => You already have a home with name [home]"));
                    p.playSound(p, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
                }else{
                    data.set(key, PersistentDataType.STRING, serializedLoc);
                    p.sendMessage(Tools.toColour("&bInfo => Home with name [home] successfully set"));
                    p.playSound(p, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
                }
            }else{
                p.sendMessage(Tools.toColour("&cError => Correct usage is [/sethome <home name>]"));
            }
        }else{
            sender.sendMessage("Error => This command must be executed by a player");
        }
        return true;
    }
    /**
    Removes the player autofill for the arguments by returning an empty arraylist.
    So then when the player does tab for the arguments it returns nothing so the player doesn't see that annoying list of players.
     */
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        return new ArrayList<>();
    }
}
