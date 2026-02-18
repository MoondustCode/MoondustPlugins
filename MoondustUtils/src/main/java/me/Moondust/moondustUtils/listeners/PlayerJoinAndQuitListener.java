package me.Moondust.moondustUtils.listeners;

import me.Moondust.moondustAPI.*;
import me.Moondust.moondustUtils.MoondustUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerJoinAndQuitListener implements Listener {

    private final MoondustUtils plugin;
    public PlayerJoinAndQuitListener(MoondustUtils plugin) {
        this.plugin = plugin;
    }

    /**
    When the player joins it sends them a message defined in the config.
    It replaces the <CODE>[PLAYER_NAME]</CODE> placeholder with the actual players name.
    It sends a message to everyone with the message defined in the config.
    This has also replaced the <CODE>[PLAYER_NAME]</CODE> placeholder with the actual players name.
    And if <CODE>heal-on-join</CODE> is true in the config it heals the player and same for feeding the player.
    Also, if the player hasn't played before or the player doesn't have an economy value set it sets the players balance to <CODE>6.7</CODE>.
     */
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e){
        Player p = e.getPlayer();
        String joinMessage = plugin.getConfig().getString("join-message");
        String broadcastJoinMessage = plugin.getConfig().getString("broadcast-join-message");
        boolean heal = plugin.getConfig().getBoolean("heal-on-join");
        boolean feed = plugin.getConfig().getBoolean("feed-on-join");

        Economy.getPlayerBal(p, plugin);

        if (!p.hasPlayedBefore() || Economy.getPlayerBal(p, plugin) == null){
            Economy.InitPlayerEco(p, plugin, 6.7);
        }

        if (heal){
            p.setHealth(20);
        }
        if (feed){
            p.setFoodLevel(20);
        }

        if (joinMessage != null){
            Tools.runLater(plugin, () -> p.sendMessage(Tools.toColour(joinMessage.replace("[PLAYER_NAME]", p.getDisplayName()))), 10L);
        }
        if (broadcastJoinMessage != null){
            e.setJoinMessage(Tools.toColour(broadcastJoinMessage.replace("[PLAYER_NAME]", p.getDisplayName())));
        }
    }

    /**
    When the player quits/leaves the game it sends everyone the message defined in the config.
    It replaces the <CODE>[PLAYER_NAME]</CODE> placeholder with the actual players name.
     */
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent e){
        Player p = e.getPlayer();
        String broadcastQuitMessage = plugin.getConfig().getString("broadcast-quit-message");

        if (broadcastQuitMessage != null){
            e.setQuitMessage(Tools.toColour(broadcastQuitMessage.replace("[PLAYER_NAME]", p.getDisplayName())));
        }
    }

}
