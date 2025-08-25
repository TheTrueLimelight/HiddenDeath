package org.limelight.hiddenMessages.listeners;


import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;


public class deathListener implements Listener {
    @EventHandler
    public void onDeathEvent(PlayerDeathEvent event){
        event.setDeathMessage(null);
    }


}
