package pluginideas.pluginideas.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class God implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can run this command");
            return true;
        }
        Player player = (Player) sender;

        if (player.isOp()) {
            player.setOp(false);
            player.sendMessage("God mode disabled");
        }

        else {
            player.setOp(true);
            player.sendMessage("God mode enabled");
        }

        return true;
    }
}
