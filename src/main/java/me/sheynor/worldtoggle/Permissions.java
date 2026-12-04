package me.sheynor.worldtoggle;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.server.permission.PermissionAPI;
import net.neoforged.neoforge.server.permission.nodes.PermissionNode;
import net.neoforged.neoforge.server.permission.nodes.PermissionTypes;

/** Read through NeoForge PermissionAPI, so LuckPerms can grant it. Defaults to operators only. */
public final class Permissions {
    // worldtoggle.admin — use /worldtoggle
    public static final PermissionNode<Boolean> ADMIN = new PermissionNode<>(
            WorldToggle.MODID, "admin", PermissionTypes.BOOLEAN,
            (player, uuid, context) -> player != null
                    && player.permissions().hasPermission(net.minecraft.server.permissions.Permissions.COMMANDS_GAMEMASTER));

    private Permissions() {}

    static boolean canToggle(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        return player == null || PermissionAPI.getPermission(player, ADMIN);
    }
}
