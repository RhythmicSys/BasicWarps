package simplexity.basicWarps.commands;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import simplexity.basicWarps.saving.Cache;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class SuggestionUtils {
    public static CompletableFuture<Suggestions> suggestWarps(@NotNull CommandContext<?> context, @NotNull SuggestionsBuilder builder) {
        CommandSourceStack css = (CommandSourceStack) context.getSource();
        if (!(css.getSender() instanceof Player)) return builder.buildFuture();
        Set<String> warpNames = Cache.getWarpNames();
        for (String name : warpNames) {
            if (name.contains(builder.getRemainingLowerCase())) builder.suggest(name);
        }
        return builder.buildFuture();
    }
}
