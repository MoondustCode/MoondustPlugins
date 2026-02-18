package me.Moondust.moondustUtils.commands;

import me.Moondust.moondustAPI.Economy;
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

public class BalCommand implements CommandExecutor, TabCompleter {
    private final MoondustUtils plugin;

    public BalCommand(MoondustUtils plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (commandSender instanceof Player p){
            if (strings.length >= 1){
                p.sendMessage("&cError => Correct usage is [/bal]");
                return true;
            }
            p.sendMessage(Tools.toColour("&bInfo => You have $" + Economy.getPlayerBal(p, plugin)));
        }else{
            commandSender.sendMessage("Error => This command must be executed by a player");
        }
        return true;
    }

    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        return new ArrayList<>();
    }
}
