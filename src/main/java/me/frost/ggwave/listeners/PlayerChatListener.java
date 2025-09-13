package me.frost.ggwave.listeners;

import io.papermc.paper.event.player.AsyncChatEvent;
import me.frost.ggwave.managers.WaveManager;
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
        String message = LegacyComponentSerializer.legacyAmpersand().serialize(event.message());
        if (message.contains("gg")) {
            message = message.replace("gg", WaveManager.getInstance().getRandomType());
        }
        if(message.contains("GG")){
            message = message.replace("GG", WaveManager.getInstance().getRandomType());
        }
        event.message(LegacyComponentSerializer.legacyAmpersand().deserialize(message));
    }
}