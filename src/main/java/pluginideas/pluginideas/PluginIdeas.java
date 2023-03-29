package pluginideas.pluginideas;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import pluginideas.pluginideas.commands.DisablePlacingBlocks;
import pluginideas.pluginideas.commands.God;

public final class PluginIdeas extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        //new MobSpawnEvent(this);
        Bukkit.getLogger().info("TOMTHEBLONDE");

        getCommand("god").setExecutor(new God());
        getCommand("disablePlacingBlocks").setExecutor(new DisablePlacingBlocks(this));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        Bukkit.getLogger().info("Server is shutting down");
    }
}
