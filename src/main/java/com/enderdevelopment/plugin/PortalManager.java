package com.enderdevelopment.plugin;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;

/**
 * Stores the two linked portals and manages their block visuals and cooldowns.
 */
public final class PortalManager {

    public enum Color { BLUE, ORANGE }

    private Location blue;
    private Location orange;
    private final java.util.Map<java.util.UUID, Long> cooldowns = new java.util.HashMap<>();

    private static final long COOLDOWN_MS = 1500;

    public boolean setPortal(Color color, Location loc) {
        Location old = (color == Color.BLUE) ? blue : orange;
        if (old != null) {
            clearBlock(old);
        }
        Block block = loc.getBlock();
        if (block.getType().isSolid() && !isPortalMaterial(block.getType())) {
            return false;
        }
        block.setType(color == Color.BLUE ? Material.LIGHT_BLUE_STAINED_GLASS : Material.ORANGE_STAINED_GLASS);
        if (color == Color.BLUE) {
            blue = loc.clone();
        } else {
            orange = loc.clone();
        }
        return true;
    }

    public Location getOther(Color color) {
        if (color == Color.BLUE) {
            return orange;
        }
        return blue;
    }

    public boolean hasBoth() {
        return blue != null && orange != null;
    }

    public boolean isPortalBlock(Location loc) {
        return (blue != null && blue.equals(loc)) || (orange != null && orange.equals(loc));
    }

    public boolean onCooldown(java.util.UUID id) {
        Long last = cooldowns.get(id);
        return last != null && System.currentTimeMillis() - last < COOLDOWN_MS;
    }

    public void markTeleport(java.util.UUID id) {
        cooldowns.put(id, System.currentTimeMillis());
    }

    private void clearBlock(Location loc) {
        Block b = loc.getBlock();
        if (isPortalMaterial(b.getType())) {
            b.setType(Material.AIR);
        }
    }

    private boolean isPortalMaterial(Material m) {
        return m == Material.LIGHT_BLUE_STAINED_GLASS || m == Material.ORANGE_STAINED_GLASS;
    }
}
