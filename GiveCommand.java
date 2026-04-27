package com.flame;

import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.event.*;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import java.util.Random;

public class FlameListener implements Listener {

    Random r = new Random();

    @EventHandler
    public void hit(EntityDamageByEntityEvent e) {
        if (!(e.getDamager() instanceof Player p)) return;
        if (!(e.getEntity() instanceof LivingEntity t)) return;

        if (!FlameItem.is(p.getInventory().getItemInMainHand())) return;

        e.setCancelled(true);

        t.damage(15, p);

        if (r.nextDouble() < 0.15) {
            t.setFireTicks(100);
        }

        Bukkit.getScheduler().runTaskLater(FlameDaggerPlugin.getInstance(), () -> {
            if (!t.isDead()) t.damage(3, p);
        }, 20L);
    }
}
