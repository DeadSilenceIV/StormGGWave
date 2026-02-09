package me.frost.ggwave.listeners;

import io.papermc.paper.event.player.AsyncChatEvent;
import me.frost.ggwave.managers.WaveManager;
import me.frost.ggwave.utils.MessageUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public class PlayerChatListener implements Listener {

    @EventHandler(priority = EventPriority.NORMAL,ignoreCancelled = true)
    public void onPlayerChat(final AsyncChatEvent event) {
        if (!WaveManager.getInstance().hasWaveStarted()) {
            return;
        }
        String rawMessage = MessageUtils.PLAIN_SERIALIZER.serialize(event.message());
        if (rawMessage.toLowerCase().contains("gg")) {
            Component message = event.message().replaceText(rbuilder -> rbuilder.match("(?i)gg").replacement(WaveManager.getInstance().getRandomTypeComponent()));
            event.message(message);
        }
    }
}