package me.Moondust.moondustUtils.commands;

import me.Moondust.moondustAPI.Tools;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class GmcCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Error >> This command must be executed by a player");
            return true;
        }

        if (args.length != 1 && args.length != 0) {
            player.sendMessage(Tools.toColour("&cError &l>> &cCorrect usage is [/gmc <player>]"));
            return true;
        }

        if (args.length == 0) {
            player.setGameMode(GameMode.CREATIVE);
            player.sendMessage(Tools.toColour("&aInfo &l>> &aYou have set your gamemode to creative"));
            player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);

        if (target == null) {
            player.sendMessage(Tools.toColour("&cError &l>> &cTarget not found"));
            return true;
        }

        target.setGameMode(GameMode.CREATIVE);
        target.playSound(target, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
        target.sendMessage(Tools.toColour("&aInfo &l>> &aYour gamemode has been set to creative by " + player.getName()));
        player.sendMessage(Tools.toColour("&aInfo &l>> &aYou have set the gamemode of " + target.getName() + " to creative"));
        player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);
        return true;
    }

    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        List<String> playerNames = new ArrayList<>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            playerNames.add(player.getName());
        }
        return playerNames;
    }
}
