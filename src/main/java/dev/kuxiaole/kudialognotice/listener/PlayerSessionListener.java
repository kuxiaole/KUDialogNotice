package dev.kuxiaole.kudialognotice.listener;

import dev.kuxiaole.kudialognotice.client.ClientProtocolResolver;
import dev.kuxiaole.kudialognotice.flow.NoticeFlowService;
import io.papermc.paper.event.player.PlayerClientLoadedWorldEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public final class PlayerSessionListener implements Listener {
    private final NoticeFlowService flows;
    private final ClientProtocolResolver protocols;

    public PlayerSessionListener(NoticeFlowService flows, ClientProtocolResolver protocols) {
        this.flows = flows;
        this.protocols = protocols;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoin(PlayerJoinEvent event) {
        flows.onPlayerJoin(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onClientLoadedWorld(PlayerClientLoadedWorldEvent event) {
        flows.onClientLoadedWorld(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuit(PlayerQuitEvent event) {
        flows.cleanup(event.getPlayer().getUniqueId());
        protocols.cleanup(event.getPlayer().getUniqueId());
    }
}
