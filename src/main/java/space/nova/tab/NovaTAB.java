package space.nova.tab;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class NovaTAB extends JavaPlugin implements Listener {
    private static final TextColor VIOLET = TextColor.color(0xA78BFA);
    private static final Component HEADER = Component.text(String.valueOf((char) 0xE000), VIOLET)
            .font(Key.key("nova", "default"))
            .append(Component.text("  NOVA", VIOLET))
            .append(Component.text(" SMP", NamedTextColor.WHITE));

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
