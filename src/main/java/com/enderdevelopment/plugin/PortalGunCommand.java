package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * /portalgun - gives the sender a Portal Gun.
 */
public final class PortalGunCommand implements CommandExecutor {

    private final PortalGunItem gun;

    public PortalGunCommand(PortalGunItem gun) {
        this.gun = gun;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use the Portal Gun.").color(NamedTextColor.RED));
            return true;
        }
        player.getInventory().addItem(gun.create());
        player.sendMessage(Component.text("You received a Portal Gun! Left-click = blue portal, right-click = orange portal.")
                .color(NamedTextColor.AQUA));
        return true;
    }
}
