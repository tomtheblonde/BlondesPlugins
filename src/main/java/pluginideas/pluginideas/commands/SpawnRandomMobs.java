package pluginideas.pluginideas.commands;

import org.bukkit.EntityEffect;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import pluginideas.pluginideas.PluginIdeas;

import java.util.Random;

public class SpawnRandomMobs implements CommandExecutor {

    private Location _location;
    private EntityType[] _mobs = new EntityType[]
    {
        //HOSTILE MOBS
            EntityType.BLAZE,
            EntityType.SPIDER,
            EntityType.CAVE_SPIDER,
            EntityType.CREEPER,
            EntityType.ENDERMAN,
            EntityType.DROWNED,
            EntityType.SKELETON,
            EntityType.EVOKER,
            EntityType.RAVAGER,
            EntityType.WITHER_SKELETON,
            EntityType.STRAY,
            EntityType.SKELETON_HORSE,
            EntityType.HUSK,
            EntityType.VEX,
            EntityType.VINDICATOR,
            EntityType.ILLUSIONER,
            EntityType.GIANT,
            EntityType.SLIME,
            EntityType.GHAST,
            EntityType.ZOMBIFIED_PIGLIN,
            EntityType.SILVERFISH,
            EntityType.MAGMA_CUBE,
            EntityType.WITCH,
            EntityType.ENDERMITE,
            EntityType.GUARDIAN,
            EntityType.SHULKER,
            EntityType.PHANTOM,
            EntityType.PILLAGER,
            EntityType.HOGLIN,
            EntityType.PIGLIN,
            EntityType.ZOGLIN,
            EntityType.ZOMBIE,
            EntityType.ZOMBIE_VILLAGER,

        //MOB BOSSES
            EntityType.ELDER_GUARDIAN,
            EntityType.ENDER_DRAGON,
            EntityType.PIGLIN_BRUTE,
            EntityType.WARDEN,
            EntityType.WITHER,

        //PASSIVE MOBS
            EntityType.DONKEY,
            EntityType.MULE,
            EntityType.BAT,
            EntityType.PIG,
            EntityType.SHEEP,
            EntityType.COW,
            EntityType.SQUID,
            EntityType.WOLF,
            EntityType.MUSHROOM_COW,
            EntityType.SNOWMAN,
            EntityType.OCELOT,
            EntityType.IRON_GOLEM,
            EntityType.CHICKEN,
            EntityType.ZOMBIE_HORSE,
            EntityType.HORSE,
            EntityType.RABBIT,
            EntityType.POLAR_BEAR,
            EntityType.LLAMA,
            EntityType.PARROT,
            EntityType.VILLAGER,
            EntityType.TURTLE,
            EntityType.COD,
            EntityType.SALMON,
            EntityType.PUFFERFISH,
            EntityType.TROPICAL_FISH,
            EntityType.DOLPHIN,
            EntityType.CAT,
            EntityType.PANDA,
            EntityType.TRADER_LLAMA,
            EntityType.WANDERING_TRADER,
            EntityType.FOX,
            EntityType.BEE,
            EntityType.STRIDER,
            EntityType.AXOLOTL,
            EntityType.GLOW_SQUID,
            EntityType.GOAT,
            EntityType.ALLAY,
            EntityType.FROG,
            EntityType.TADPOLE
    };


    private Player _player;
    private PluginIdeas _plugin;
    private boolean _enabled;

    public SpawnRandomMobs(PluginIdeas plugin) {
        _plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can run this command");
            return true;
        }

        _player = (Player) sender;

        _enabled = !_enabled;

        new BukkitRunnable() {
            @Override
            public void run() {
                if (_enabled == true) {
                    _location = _player.getLocation();

                    Random random = new Random();
                    int index = random.nextInt(_mobs.length);

                    EntityType randomMob = _mobs[index];

                    _location.getWorld().spawnEntity(_location, randomMob);
                    sender.sendMessage("A wild " + randomMob + " appeared!");
                }

                else {
                    this.cancel();
                }
            }
        }.runTaskTimer(_plugin, 0, 30*20);

        return true;
    }
}
