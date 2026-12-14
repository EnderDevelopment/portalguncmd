package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.util.Vector;

/**
 * Handles placing portals with the gun and teleporting through them.
 */
public final class PortalListener implements Listener {

    private final Main plugin;
    private final PortalGunItem gun;
    private final PortalManager portals;

    public PortalListener(Main plugin, PortalGunItem gun, PortalManager portals) {
        this.plugin = plugin;
        this.gun = gun;
        this.portals = portals;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        Action action = event.getAction();
        if (action != Action.LEFT_CLICK_BLOCK && action != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Player player = event.getPlayer();
        if (!gun.isPortalGun(player.getInventory().getItemInMainHand())) {
            return;
        }
        event.setCancelled(true);
        if (event.getClickedBlock() == null) {
            return;
        }
        Location target = event.getClickedBlock().getRelative(event.getBlockFace()).getLocation();
        PortalManager.Color color =
                (action == Action.LEFT_CLICK_BLOCK) ? PortalManager.Color.BLUE : PortalManager.Color.ORANGE;
        if (portals.setPortal(color, target)) {
            player.sendMessage(Component.text(
                    (color == PortalManager.Color.BLUE ? "Blue" : "Orange") + " portal placed!")
                    .color(color == PortalManager.Color.BLUE ? NamedTextColor.BLUE : NamedTextColor.GOLD));
        } else {
            player.sendMessage(Component.text("You cannot place a portal inside a solid block!")
                    .color(NamedTextColor.RED));
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        Location blockLoc = player.getLocation().getBlock().getLocation();
        if (!portals.isPortalBlock(blockLoc)) {
            return;
        }
        if (!portals.hasBoth()) {
            return;
        }
        if (portals.onCooldown(player.getUniqueId())) {
            return;
        }
        PortalManager.Color color = blockLoc.getBlock().getType() == org.bukkit.Material.LIGHT_BLUE_STAINED_GLASS
                ? PortalManager.Color.BLUE : PortalManager.Color.ORANGE;
        Location dest = portals.getOther(color);
        if (dest == null) {
            return;
        }
        Location exit = dest.clone().add(0.5, 0, 0.5);
        exit.setYaw(player.getLocation().getYaw());
        exit.setPitch(player.getLocation().getPitch());
        Vector velocity = player.getVelocity().clone();
        player.teleport(exit);
        player.setVelocity(velocity);
        portals.markTeleport(player.getUniqueId());
        player.sendMessage(Component.text("Whoosh!").color(NamedTextColor.LIGHT_PURPLE));
    }
}
