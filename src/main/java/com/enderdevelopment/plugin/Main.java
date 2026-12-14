package com.enderdevelopment.plugin;

import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    private PortalManager portals;

    @Override
    public void onEnable() {
        portals = new PortalManager();
        PortalGunItem gun = new PortalGunItem(this);
        PortalGunCommand cmd = new PortalGunCommand(gun);
        PluginCommand command = getCommand("portalgun");
        if (command != null) {
            command.setExecutor(cmd);
        }
        Bukkit.getPluginManager().registerEvents(new PortalListener(this, gun, portals), this);
        getLogger().info("PortalGun enabled. Use /portalgun to get the gun.");
    }

    @Override
    public void onDisable() {
        getLogger().info("PortalGun disabled.");
    }
}
