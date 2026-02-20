package me.Moondust.moondustUtils.commands;

import me.Moondust.moondustAPI.Homes;
import me.Moondust.moondustAPI.Tools;
import me.Moondust.moondustUtils.MoondustUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DelHomeCommand implements CommandExecutor, TabCompleter {

    private final MoondustUtils plugin;

    public DelHomeCommand(MoondustUtils plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Error >> This command must be executed by a player");
            return true;
        }

        if (args.length != 1) {
            player.sendMessage(Tools.toColour("&cError &l>> &cCorrect usage is [/delhome <home name>]"));
            return true;
        }

        String homeName = args[0];
        Homes.delHome(plugin, player, homeName);

        return true;
    }

    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            return new ArrayList<>();
        }
        return Homes.getHomes(player);
    }
}
