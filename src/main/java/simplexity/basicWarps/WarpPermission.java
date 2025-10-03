package simplexity.basicWarps;

import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.jetbrains.annotations.NotNull;

public enum WarpPermission {

    TELEPORT(new Permission("warp.use", "Allows someone to teleport to warps that are already set", PermissionDefault.TRUE)),
    WARP_SET(new Permission("warp.set", "Allows someone to create a new warp location", PermissionDefault.OP)),
    WARP_DELETE(new Permission("warp.delete", "Allows someone to delete a warp that already exists", PermissionDefault.OP));

    private final Permission permission;

    WarpPermission(Permission permission) {
        this.permission = permission;
    }

    @NotNull
    public Permission getPermission() {
        return permission;
    }
}
