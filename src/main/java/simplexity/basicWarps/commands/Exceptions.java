package simplexity.basicWarps.commands;

import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import io.papermc.paper.command.brigadier.MessageComponentSerializer;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import simplexity.basicWarps.BasicWarps;
import simplexity.basicWarps.config.LocaleMessage;

public class Exceptions {
    private static final MiniMessage miniMessage = BasicWarps.getMiniMessage();

    public static final SimpleCommandExceptionType MUST_BE_PLAYER = new SimpleCommandExceptionType(
            MessageComponentSerializer.message().serialize(
                    miniMessage.deserialize(
                            LocaleMessage.ERROR_MUST_BE_PLAYER.getMessage()
                    )
            )
    );

    public static final SimpleCommandExceptionType WARP_ALREADY_EXISTS = new SimpleCommandExceptionType(
            MessageComponentSerializer.message().serialize(
                    miniMessage.deserialize(
                            LocaleMessage.ERROR_WARP_ALREADY_EXISTS.getMessage()
                    )
            )
    );

    public static final DynamicCommandExceptionType NO_WARP_BY_THAT_NAME = new DynamicCommandExceptionType(warpName ->
            MessageComponentSerializer.message().serialize(
            miniMessage.deserialize(
                    LocaleMessage.ERROR_NO_WARP_BY_NAME.getMessage(),
                    Placeholder.parsed("name", warpName.toString())
            )
    ));


}
