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
import pluginideas.pluginideas.PluginIdeas;

public class DisablePlacingBlocks implements CommandExecutor, Listener {
    private Player _player;
    private PluginIdeas _plugin;
    private boolean _enabled = false;

    public DisablePlacingBlocks(PluginIdeas plugin) {
        _plugin = plugin;
    }


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can run this command");
            return true;
        }

        _player = (Player) sender;
        Bukkit.getPluginManager().registerEvents(this, _plugin);

        boolean toggle = !_enabled;
        _enabled = toggle;

        return true;
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if (_enabled) {
            Material block = event.getBlock().getType();

            if (block != Material.ENDER_EYE &&
                block != Material.END_PORTAL_FRAME &&
                block != Material.WATER_BUCKET &&
                block != Material.LAVA_BUCKET &&
                block != Material.FLINT_AND_STEEL &&
                block != Material.FIRE &&
                block != Material.FIRE_CHARGE &&
                block != Material.TORCH)
            {
                event.setCancelled(true);
            }
        }
    }
}
