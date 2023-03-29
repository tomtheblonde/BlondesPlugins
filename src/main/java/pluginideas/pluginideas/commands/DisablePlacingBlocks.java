package pluginideas.pluginideas.commands;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import pluginideas.pluginideas.PluginIdeas;
import pluginideas.pluginideas.handlers.MobSpawnEvent;

public class DisablePlacingBlocks implements CommandExecutor, Listener {
    private PluginIdeas _plugin;
    public DisablePlacingBlocks(PluginIdeas plugin) {
        _plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can run this command");
            return true;
        }

        Bukkit.getPluginManager().registerEvents(this, _plugin);

        return true;
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {

        Block block = event.getBlock();

        if (block.getType() != Material.ENDER_EYE || block.getType() != Material.WATER_BUCKET || block.getType() != Material.LAVA_BUCKET)
        {
            event.setCancelled(true);
        }


    }
}
