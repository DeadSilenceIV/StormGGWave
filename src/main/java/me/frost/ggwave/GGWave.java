package me.frost.ggwave;

import it.pino.zelchat.api.ZelChatAPI;
import me.frost.ggwave.commands.BaseCommand;
import me.frost.ggwave.commands.execute.GGWaveCommand;
import me.frost.ggwave.listeners.GGChatModule;
import me.frost.ggwave.listeners.PlayerChatListener;
import me.frost.ggwave.yaml.FileHandler;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class GGWave extends JavaPlugin {
    
    @Nullable
    private FileHandler config;

    @Nullable ZelChatAPI zelChatAPI;

    @Override
    public void onEnable() {
        getLogger().info("[]==========[StormGGWave]==========[]");
        getLogger().info("Loading config...");
        config = new FileHandler(this, "config", true);
        registerHandler();
        getLogger().info("Registering commands...");
        registerCommands(new GGWaveCommand());
        getLogger().info("[]==========[StormGGWave]==========[]");
    }

    @NotNull
    private FileHandler getFileHandler() {
        return Objects.requireNonNull(config, "Configuration handler has not been initialized yet!");
    }
    
    @Override
    public @NotNull FileConfiguration getConfig() {
        return getFileHandler().getConfig();
    }

    @Override
    public void reloadConfig() {
        getFileHandler().reload();
    }

    private void registerCommands(final BaseCommand... commands) {
        for (final BaseCommand command : commands) {
            command.register(this);
        }
    }

    private void registerHandler(){
        if(Bukkit.getPluginManager().getPlugin("ZelChat") != null){
            getLogger().info("Found ZelChat, hooking into it...");
            zelChatAPI = ZelChatAPI.get();
            zelChatAPI.getModuleManager().register(this, new GGChatModule());
            getLogger().info("Successfully hooked into ZelChat!");
            return;
        }

        getLogger().info("Registering listeners...");
        Bukkit.getPluginManager().registerEvents(new PlayerChatListener(), this);
    }
}