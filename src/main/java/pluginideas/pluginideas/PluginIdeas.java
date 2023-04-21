package pluginideas.pluginideas;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import pluginideas.pluginideas.commands.God;
import pluginideas.pluginideas.commands.SpawnRandomMobs;

public final class PluginIdeas extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        //getCommand("disablePlacingBlocks").setExecutor(new DisablePlacingBlocks(this));
        getCommand("god").setExecutor(new God(this));
        getCommand("spawnRandomMobs").setExecutor(new SpawnRandomMobs(this));

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        Bukkit.getLogger().info("Server is shutting down");
    }
}
