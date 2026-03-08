package kys.dude;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.configuration.file.FileConfiguration;


public class MyCrap extends JavaPlugin {
    String bukkitVer = getServer().getBukkitVersion();
    
   
    @Override
    public void onEnable() {
        if (bukkitVer.contains("1.21.11") || bukkitVer.matches("^(2[6-9]|[3-9][0-9])\\..*")) {
            getLogger().severe("Incompatible server version detected. Disabling plugin...");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        
        
        getServer().getPluginManager().registerEvents(new check1(), this);
        
        getLogger().info("InvisHider Active!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin shutting down...");
    }
}