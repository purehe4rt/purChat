package dev.pureheart.chat;

import lombok.Getter;

@Getter
public class ConfigManager {

    private final Loader loader;

    public ConfigManager(Loader loader) {
        this.loader = loader;
        reload();
    }

    private String chatFormat;

    public void reload() {
        loader.reloadConfig();

        chatFormat = loader.getConfig().getString(
                "chat_format",
                "<aqua>Чат</aqua> <dark_gray>⋅</dark_gray> <white><player></white> <gray>→</gray> <aqua><message><aqua>"
        );
    }
}
