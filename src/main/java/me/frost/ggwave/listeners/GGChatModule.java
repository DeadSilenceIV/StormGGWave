package me.frost.ggwave.listeners;

import it.pino.zelchat.api.message.ChatMessage;
import it.pino.zelchat.api.message.channel.ChannelType;
import it.pino.zelchat.api.message.state.MessageState;
import it.pino.zelchat.api.module.ChatModule;
import it.pino.zelchat.api.module.annotation.ChatModuleSettings;
import it.pino.zelchat.api.module.priority.ModulePriority;
import me.frost.ggwave.managers.WaveManager;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;


@ChatModuleSettings(
        pluginOwner = "StormGGWave",
        priority = ModulePriority.NORMAL
)
public final class GGChatModule implements ChatModule {


    @Override
    public void handleChatMessage(final @NotNull ChatMessage chatMessage) {

        if (chatMessage.getState() == MessageState.CANCELLED || chatMessage.getState() == MessageState.FILTERED)
            return;

        if (chatMessage.getChannel().getType() != ChannelType.EVERYONE) return;

        if (!WaveManager.getInstance().hasWaveStarted()) return;

        if (!chatMessage.getRawMessage().toLowerCase().contains("gg")) return;

        Component message = chatMessage.getMessage();

        final var randomType = WaveManager.getInstance().getRandomTypeComponent();
        message = message.replaceText(rbuilder -> rbuilder.match("(?i)gg").replacement(randomType));

        chatMessage.setMessage(message);

    }
}
