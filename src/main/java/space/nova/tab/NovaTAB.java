package space.nova.tab;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class NovaTAB extends JavaPlugin implements Listener {
    private static final int[] GRADIENT = {0xF2E4D5, 0xE7B5A7, 0xD97770, 0xC94B4B, 0x8F252B};
    private static final String RULE = "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━";

    private static Component gradient(String text) {
        int[] chars = text.codePoints().toArray();
        Component result = Component.empty();
        for (int i = 0; i < chars.length; i++) {
            double position = chars.length <= 1 ? 0 : (double) i / (chars.length - 1);
            double scaled = position * (GRADIENT.length - 1);
            int segment = Math.min(GRADIENT.length - 2, (int) scaled);
            double t = scaled - segment;
            int a = GRADIENT[segment], b = GRADIENT[segment + 1];
            int r = (int) (((a >> 16) & 255) * (1 - t) + ((b >> 16) & 255) * t);
            int g = (int) (((a >> 8) & 255) * (1 - t) + ((b >> 8) & 255) * t);
            int bl = (int) ((a & 255) * (1 - t) + (b & 255) * t);
            result = result.append(Component.text(new String(Character.toChars(chars[i])),
                    TextColor.color(r, g, bl)));
        }
        return result;
    }

    private static Component header() {
        return Component.text(" \n")
                .append(gradient("          NOVA SMP          "))
                .append(Component.text("\n"))
                .append(Component.text("       SURVIVAL NETWORK       ", TextColor.color(0xE7B5A7)))
                .append(Component.text("\n"))
                .append(gradient(" " + RULE + " "));
    }

    private static Component footer(int online, int maximum) {
        return gradient(" " + RULE + " ")
                .append(Component.text("\n"))
                .append(Component.text("          ONLINE  ", TextColor.color(0xF2E4D5)))
                .append(Component.text(online + " / " + maximum, TextColor.color(0xC94B4B)))
                .append(Component.text("\n"))
                .append(Component.text(" " + RULE + " ", TextColor.color(0xD97770)))
                .append(Component.text("\n "));
    }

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
        Component header = header();
        Component footer = footer(online, maximum);
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendPlayerListHeaderAndFooter(header, footer);
            player.playerListName(gradient(player.getName()));
        }
    }
}
