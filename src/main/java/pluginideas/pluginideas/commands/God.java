package pluginideas.pluginideas.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import pluginideas.pluginideas.PluginIdeas;

public class God implements CommandExecutor, Listener {
    private Player _player;
    private PluginIdeas _plugin;
    private boolean _enabled = false;

    public God(
            PluginIdeas plugin
    ) {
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
    public void onEntityDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player)
        {
            Player player = (Player) event.getEntity();
            if (player.getPlayer() == _player.getPlayer())
            {
                event.setCancelled(_enabled);
            }
        }
    }
}
