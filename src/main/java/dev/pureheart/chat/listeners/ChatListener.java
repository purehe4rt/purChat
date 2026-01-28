package dev.pureheart.chat.listeners;

import dev.pureheart.chat.Loader;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class ChatListener implements Listener {

    private final Loader loader;
    private final MiniMessage mm = MiniMessage.miniMessage();

    public ChatListener(Loader loader) {
        this.loader = loader;
    }

    @EventHandler
    public void onChat(AsyncChatEvent e) {
        e.renderer((s, sdn, m, v) -> {
            String format = loader.getConfigManager().getChatFormat();
            return mm.deserialize(
                    format,
                    Placeholder.component("player", sdn),
                    Placeholder.component("message", m)
            );
        });
    }
}