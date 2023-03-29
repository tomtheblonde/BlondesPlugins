package pluginideas.pluginideas.handlers;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Zombie;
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

        ItemStack[] armour = new ItemStack[3];

        armour[0] = new ItemStack(Material.NETHERITE_HELMET);
        armour[1] = new ItemStack(Material.NETHERITE_CHESTPLATE);
        armour[2] = new ItemStack(Material.NETHERITE_LEGGINGS);
        armour[3] = new ItemStack(Material.NETHERITE_BOOTS);

        if(event.getEntityType() == EntityType.SKELETON)
        {
            Skeleton skeleton = (Skeleton)event.getEntity();

            skeleton.getEquipment().setArmorContents(armour);
        }

        else if (event.getEntityType() == EntityType.ZOMBIE)
        {
            Zombie zombie = (Zombie)event.getEntity();

            zombie.getEquipment().setArmorContents(armour);


        }
    }
}
