package simplexity.basicWarps;

import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import io.papermc.paper.command.brigadier.MessageComponentSerializer;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class Exceptions {
    private static final MiniMessage miniMessage = BasicWarps.getMiniMessage();

    public static final SimpleCommandExceptionType MUST_BE_PLAYER = new SimpleCommandExceptionType(
            MessageComponentSerializer.message().serialize(
                    miniMessage.deserialize(
                            LocaleMessage.ERROR_MUST_BE_PLAYER.getMessage()
                    )
            )
    );
}
