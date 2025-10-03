package simplexity.basicWarps;

import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.Player;

public class SetWarp {

    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("setwarp")
                .requires(SetWarp::canExecute);
    }

    private static boolean canExecute(CommandSourceStack css) {
        return css.getSender().hasPermission(WarpPermission.WARP_SET.getPermission()) && css.getSender() instanceof Player;

    }
}
