package org.limelight.hiddenMessages;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.limelight.hiddenMessages.listeners.deathListener;
import org.limelight.hiddenMessages.listeners.joinAndLeaveListener;

public final class HiddenDeath extends JavaPlugin {

    @Override
    public void onEnable() {
        FileConfiguration config = this.getConfig();

        //If the config hasn't been set before then set it
        if (config.getKeys(true).isEmpty()){
            config.set("joinAndLeaveMessages" , false);
            config.set("deathMessages" , false);
            saveConfig();
        }
        
        //Load from config
        boolean joinAndLeaveMessages = config.getBoolean("joinAndLeaveMessages");
        boolean deathMessages = config.getBoolean("deathMessages");

        //Load the events
        if (!deathMessages) {
            getServer().getPluginManager().registerEvents(new deathListener(), this);
        }
        if (!joinAndLeaveMessages){
            getServer().getPluginManager().registerEvents(new joinAndLeaveListener(), this);
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
