package simplexity.basicWarps.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import simplexity.basicWarps.saving.Cache;
import simplexity.basicWarps.config.LocaleMessage;
import simplexity.basicWarps.WarpPermission;

public class SetWarp {

    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("setwarp")
                .requires(SetWarp::canExecute)
                .then(Commands.argument("warp_name", StringArgumentType.word())
                        .executes(SetWarp::execute)).build();
    }

    private static boolean canExecute(CommandSourceStack css) {
        return css.getSender().hasPermission(WarpPermission.WARP_SET.getPermission());
    }

    private static int execute(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        if (!(ctx.getSource().getSender() instanceof Player player)) throw Exceptions.MUST_BE_PLAYER.create();
        String warpName = StringArgumentType.getString(ctx, "warp_name").toLowerCase();
        Location location = Cache.getWarp(warpName);
        if (location != null) throw Exceptions.WARP_ALREADY_EXISTS.create();
        location = player.getLocation();
        Cache.saveWarp(warpName, location);
        player.sendRichMessage(LocaleMessage.WARP_CREATED.getMessage(),
                Placeholder.parsed("name", warpName));
        return Command.SINGLE_SUCCESS;
    }

}
