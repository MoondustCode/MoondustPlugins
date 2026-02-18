package me.Moondust.moondustUtils.commands;

import me.Moondust.moondustAPI.Economy;
import me.Moondust.moondustAPI.Tools;
import me.Moondust.moondustUtils.MoondustUtils;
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

public class BalCommand implements CommandExecutor, TabCompleter {
    private final MoondustUtils plugin;

    public BalCommand(MoondustUtils plugin) {
        this.plugin = plugin;
    }

    /*
     * Handle the /bal command
     *
     * If the sender is not a player, send an error message and stop processing.
     * If the argument count isn't 0, send a usage error message and stop processing.
     *
     * Send the player a message with their current balance.
     * Play a sound effect.
     */

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Error >> This command must be executed by a player");
            return true;
        }

        if (args.length != 0) {
            player.sendMessage(Tools.toColour("&cError &l>> &cCorrect usage is [/bal]"));
            return true;
        }

        player.sendMessage(Tools.toColour("&aInfo &l>> &aYou currently have $" + Economy.getPlayerBal(player, plugin)));
        player.playSound(player, Sound.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE, 1.0f, 1.0f);

        return true;
    }

    /*
     * Removes the player autofill for the arguments by returning an empty arraylist.
     * So then when the player does tab for the arguments it returns nothing so the player doesn't see that annoying list of players.
     */
    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        return new ArrayList<>();
    }
}
