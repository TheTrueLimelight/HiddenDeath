package org.limelight.hiddenMessages;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.limelight.hiddenMessages.listeners.deathListener;
import org.limelight.hiddenMessages.listeners.joinAndLeaveListener;
import org.limelight.hiddenMessages.listeners.shownDeathListener;

public final class HiddenDeath extends JavaPlugin {

    public static boolean joinAndLeaveMessages;
    public static boolean deathMessages;

    @Override
    public void onEnable() {
        FileConfiguration config = this.getConfig();

        //If the config hasn't been set before then set it
        if (config.getInt("isSetup") == 0){
            config.set("isSetup",1);
            config.set("joinAndLeaveMessages" , false);
            config.set("deathMessages" , false);
            saveConfig();
        }

        //Load from config
         joinAndLeaveMessages = config.getBoolean("joinAndLeaveMessages");
         deathMessages = config.getBoolean("deathMessages");

        //Load the events
        getServer().getPluginManager().registerEvents(new shownDeathListener(), this);
        getServer().getPluginManager().registerEvents(new joinAndLeaveListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
