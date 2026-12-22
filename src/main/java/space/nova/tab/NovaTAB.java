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
    // Em spaces add breathing room and make the vanilla player list wider.
    private static final Component HEADER = Component.text("\u2003\u2003", NamedTextColor.WHITE)
            .append(Component.text("NOVA", NamedTextColor.WHITE))
            .append(Component.text(" SMP", NamedTextColor.GRAY))
            .append(Component.text("\u2003\u2003", NamedTextColor.WHITE));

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
        Component footer = Component.text("\u2003\u2003ONLINE  ", NamedTextColor.GRAY)
                .append(Component.text(online + "/" + maximum, NamedTextColor.WHITE))
                .append(Component.text("\u2003\u2003", NamedTextColor.GRAY));

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendPlayerListHeaderAndFooter(HEADER, footer);
            player.playerListName(Component.text(player.getName(), NamedTextColor.WHITE));
        }
    }
}
