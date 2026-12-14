package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * Creates and identifies the Portal Gun item.
 */
public final class PortalGunItem {

    public static final String TAG = "portal_gun";

    private final NamespacedKey key;

    public PortalGunItem(Main plugin) {
        this.key = new NamespacedKey(plugin, TAG);
    }

    public ItemStack create() {
        ItemStack item = new ItemStack(Material.DIAMOND_HOE);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        meta.displayName(Component.text("Portal Gun").color(NamedTextColor.AQUA));
        meta.lore(java.util.List.of(
                Component.text("Left-click: place BLUE portal").color(NamedTextColor.BLUE),
                Component.text("Right-click: place ORANGE portal").color(NamedTextColor.GOLD)
        ));
        meta.setUnbreakable(true);
        meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, TAG);
        item.setItemMeta(meta);
        return item;
    }

    public boolean isPortalGun(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return false;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return false;
        }
        String tag = meta.getPersistentDataContainer().get(key, PersistentDataType.STRING);
        return TAG.equals(tag);
    }
}
