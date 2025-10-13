package org.limelight.hiddenMessages.listeners;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import static org.limelight.hiddenMessages.HiddenDeath.deathMessages;

public class shownDeathListener implements Listener {
    @EventHandler
    public void onDeathEvent(PlayerDeathEvent event){
        String opMessage = "";
        opMessage = opMessage.copyValueOf(event.getDeathMessage().toCharArray(),0,event.getDeathMessage().length());
        event.setDeathMessage(null);

        if (deathMessages) {
            String deathMessage = ChatColor.RED + event.getPlayer().getName() + ChatColor.DARK_RED +" has died";

            for (Player player : Bukkit.getOnlinePlayers()) {
                if (!player.isOp()) {
                    player.sendMessage(deathMessage);
                }
                else if (player.isOp()){
                    player.sendMessage(opMessage);
                }
            }
        }
    }

}
