package pluginideas.pluginideas.handlers;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Skeleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.inventory.ItemStack;
import pluginideas.pluginideas.PluginIdeas;

public class MobSpawnEvent implements Listener {
    public MobSpawnEvent(PluginIdeas plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void OnMobSpawn(CreatureSpawnEvent event) {
        if(event.getEntityType() == EntityType.SKELETON) {
            Skeleton skeleton = (Skeleton)event.getEntity();

            skeleton.setArrowCooldown(-1);
            skeleton.getEquipment().setHelmet(new ItemStack(Material.NETHERITE_HELMET));
        }
    }
}
