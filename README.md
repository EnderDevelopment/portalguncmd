# PortalGunCmd - Portal Gun Plugin for Minecraft

PortalGunCmd is a lightweight Paper plugin for Minecraft 1.21 that adds a working Portal Gun to the game. With a single command, players receive a custom Portal Gun item that lets them place two linked portals - a blue portal and an orange portal - on any block surface. Walking into one portal instantly teleports the player to the other, preserving their look direction and velocity, just like a real portal gun. Portals are visualized with light blue and orange stained glass, can be repositioned at any time by shooting again, and include a short teleport cooldown to prevent accidental loops. The plugin uses no external dependencies beyond the Paper API, is fully self-contained, and protects its custom item from being duplicated by other players through a persistent data tag.

## Install

1. Build the plugin with Maven: run `mvn clean package` in the project root. The compiled jar (`plugin.jar`) is created in the `target/` folder.
2. Copy `plugin.jar` into the `plugins/` folder of your Paper (or compatible) Minecraft 1.21 server.
3. Restart or reload the server. The console will show `PortalGun enabled. Use /portalgun to get the gun.`

## Use

1. Make sure you have the `portalgun.use` permission (granted to all players by default).
2. Run `/portalgun` in game. You receive a Portal Gun (a diamond hoe named "Portal Gun" with usage lore).
3. Left-click a block with the gun to place the BLUE portal in the space next to the clicked block.
4. Right-click a block with the gun to place the ORANGE portal.
5. Once both portals exist, walk into one of them to teleport to the other. Your rotation and velocity are preserved. A 1.5-second cooldown prevents instant back-and-forth teleporting.
6. Shooting a new portal of the same color removes the old one automatically. Portals cannot be placed inside solid blocks; the plugin tells you if the placement is invalid.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/7b94fbbe-5b0b-4c94-870c-8d5004d180b6?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=7b94fbbe-5b0b-4c94-870c-8d5004d180b6
