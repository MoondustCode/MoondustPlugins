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
    If the person who send the command is a player then it gets the players persistent data container.
    Next it checks if the argument length if equal to 1 and if so it sets that argument to the homeName variable.
    Then if the player has a home with that name it teleports them there and if not it says there isn't a home with that name
     */
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player p){
            PersistentDataContainer data = p.getPersistentDataContainer();

            if (args.length == 1){
                String homeName = args[0];
                NamespacedKey key = new NamespacedKey(plugin, homeName);

                if (data.has(key, PersistentDataType.STRING)){
                    String serializedLoc = data.get(key, PersistentDataType.STRING);
                    try {
                        assert serializedLoc != null;
                        String[] parts = serializedLoc.split(",");
                        World world = Bukkit.getWorld(parts[0]);

                        if (world == null){
                            p.sendMessage(Tools.toColour("&cError => The world for this home is not loaded or has been deleted"));
                            return true;
                        }

                        double x = Double.parseDouble(parts[1]);
                        double y = Double.parseDouble(parts[2]);
                        double z = Double.parseDouble(parts[3]);

                        Location loc = new Location(world, x, y, z);
                        p.teleport(loc);
                        p.sendMessage(Tools.toColour("&bInfo => Teleported to home with name [" + homeName + "]"));
                    } catch (Exception e){
                        p.sendMessage(Tools.toColour("&cError => An error occurred while teleporting"));
                        plugin.getLogger().severe("Error => Error teleporting player " + p.getName());
                    }
                }else{
                    p.sendMessage(Tools.toColour("&cError => You do not have a home with name [" + homeName + "]"));
                }

                p.playSound(p, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
            }else{
                p.sendMessage(Tools.toColour("&cError => Correct usage is [/home <home name>]"));
            }
        }else{
            sender.sendMessage("Error => This command must be executed by a player");
        }
        return true;
    }

    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        return new ArrayList<>();
    }
}