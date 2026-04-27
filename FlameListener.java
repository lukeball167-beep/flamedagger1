package com.flame;

import org.bukkit.*;
import org.bukkit.inventory.*;
import org.bukkit.persistence.*;
import org.bukkit.NamespacedKey;

public class FlameItem {

    public static ItemStack create() {
        ItemStack item = new ItemStack(Material.CARROT_ON_A_STICK);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName("§cFlame Stiletto");
        meta.setCustomModelData(1001);

        NamespacedKey key = new NamespacedKey(FlameDaggerPlugin.getInstance(), "flame");
        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte)1);

        item.setItemMeta(meta);
        return item;
    }

    public static boolean is(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        NamespacedKey key = new NamespacedKey(FlameDaggerPlugin.getInstance(), "flame");
        return item.getItemMeta().getPersistentDataContainer().has(key, PersistentDataType.BYTE);
    }
}
