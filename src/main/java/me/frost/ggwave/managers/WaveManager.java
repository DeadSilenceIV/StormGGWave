package me.frost.ggwave.managers;

import me.frost.ggwave.GGWave;
import me.frost.ggwave.utils.ColorUtil;
import me.frost.ggwave.utils.MessageUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;

public class WaveManager {

    private static WaveManager instance = null;

    private final GGWave plugin = GGWave.getPlugin(GGWave.class);

    private final AtomicBoolean waveStarted = new AtomicBoolean(false);

    public static WaveManager getInstance() {
        return (instance == null ? instance = new WaveManager() : instance);
    }

    public void startWave(final long seconds) {
        if (hasWaveStarted()) {
            return;
        }
        waveStarted.set(true);
        MessageUtils.getInstance().broadcastMessageList(plugin.getConfig().getStringList("messages.WAVE-START"));
        Bukkit.getScheduler().runTaskLater(plugin, this::stopWave, 20 * seconds);
    }

    public void stopWave() {
        if (!hasWaveStarted()) {
            return;
        }
        waveStarted.set(false);
        MessageUtils.getInstance().broadcastMessageList(plugin.getConfig().getStringList("messages.WAVE-END"));
    }

    public boolean hasWaveStarted() {
        return waveStarted.get();
    }

    private String getRandomMessage(){
        final List<String> types = plugin.getConfig().getStringList("ggwave-messages");
        return types.get(ThreadLocalRandom.current().nextInt(types.size()));
    }

    public String getRandomType() {
        final var random = getRandomMessage();
        return ColorUtil.colorString(random);
    }

    public Component getRandomTypeComponent() {
        final var random = getRandomMessage();
        return MessageUtils.MINI_MESSAGE.deserialize(random);
    }
}