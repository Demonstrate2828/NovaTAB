package space.nova.tab;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class NovaTAB extends JavaPlugin implements Listener {
    // Use standard text only: custom Java font glyphs render as missing-character boxes
    // on clients that do not support the server resource-pack font provider (including Bedrock).
    private static final Component HEADER = Component.text("NOVA", NamedTextColor.WHITE)
            .append(Component.text(" SMP", NamedTextColor.GRAY));

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        Bukkit.getScheduler().runTaskTimer(this, this::refreshAll, 1L, 40L);
        getLogger().info("NovaTAB enabled.");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Bukkit.getScheduler().runTask(this, this::refreshAll);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Bukkit.getScheduler().runTask(this, this::refreshAll);
    }

    private void refreshAll() {
        int online = Bukkit.getOnlinePlayers().size();
        int maximum = Bukkit.getMaxPlayers();
        Component footer = Component.text("ONLINE  ", NamedTextColor.GRAY)
                .append(Component.text(online + "/" + maximum, NamedTextColor.WHITE));

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendPlayerListHeaderAndFooter(HEADER, footer);
            player.playerListName(Component.text(player.getName(), NamedTextColor.WHITE));
        }
    }
}
