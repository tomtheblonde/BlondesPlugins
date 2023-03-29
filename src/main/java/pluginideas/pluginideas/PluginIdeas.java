package pluginideas.pluginideas;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import pluginideas.pluginideas.commands.DisablePlacingBlocks;
import pluginideas.pluginideas.commands.God;

public final class PluginIdeas extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        getCommand("god").setExecutor(new God(this));
        getCommand("disablePlacingBlocks").setExecutor(new DisablePlacingBlocks(this));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        Bukkit.getLogger().info("Server is shutting down");
    }
}
