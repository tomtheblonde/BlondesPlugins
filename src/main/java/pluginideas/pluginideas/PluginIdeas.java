package pluginideas.pluginideas;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import pluginideas.pluginideas.handlers.MobSpawnEvent;

public final class PluginIdeas extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        Bukkit.getLogger().info("Hello world!");
         new MobSpawnEvent(this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        Bukkit.getLogger().info("Shutting down");
    }
}
