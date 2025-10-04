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
import simplexity.basicWarps.WarpPermission;
import simplexity.basicWarps.config.LocaleMessage;
import simplexity.basicWarps.saving.Cache;

public class DelWarp {

    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("delwarp")
                .requires(DelWarp::canExecute)
                .then(Commands.argument("warp_name", StringArgumentType.word())
                        .suggests(SuggestionUtils::suggestWarps)
                        .executes(DelWarp::execute)).build();
    }

    private static boolean canExecute(CommandSourceStack css) {
        return css.getSender().hasPermission(WarpPermission.WARP_DELETE.getPermission());
    }

    private static int execute(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        if (!(ctx.getSource().getSender() instanceof Player player)) throw Exceptions.MUST_BE_PLAYER.create();
        String warpName = StringArgumentType.getString(ctx, "warp_name").toLowerCase();
        Location location = Cache.getWarp(warpName);
        if (location == null) throw Exceptions.NO_WARP_BY_THAT_NAME.create(warpName);
        Cache.deleteWarp(warpName);
        player.sendRichMessage(LocaleMessage.WARP_DELETED.getMessage(),
                Placeholder.parsed("name", warpName));
        return Command.SINGLE_SUCCESS;
    }
}
