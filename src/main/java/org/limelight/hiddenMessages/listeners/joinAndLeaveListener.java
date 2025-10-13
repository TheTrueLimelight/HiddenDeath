package org.limelight.hiddenMessages.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import static org.limelight.hiddenMessages.HiddenDeath.joinAndLeaveMessages;

public class joinAndLeaveListener implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
        if (!joinAndLeaveMessages)
        event.setJoinMessage(null);
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event){
        if (!joinAndLeaveMessages)
        event.setQuitMessage(null);
    }
}
