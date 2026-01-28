package dev.pureheart.chat;

import dev.pureheart.chat.listeners.ChatListener;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public final class Loader extends JavaPlugin {

    private ConfigManager configManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        configManager = new ConfigManager(this);

        getServer().getPluginManager().registerEvents(new ChatListener(this), this);
    }
}
