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
        return Component.text("\n")
                .append(gradient("NOVA SMP"))
                .append(Component.text("\n\n"));
    }

    private static Component footer(Player player) {
        TextColor muted = TextColor.color(0xB9AAA4);
        TextColor cream = TextColor.color(0xF2E4D5);
        TextColor red = TextColor.color(0xD97770);
        return Component.text("\n")
                .append(Component.text("Онлайн: ", muted))
                .append(Component.text(Integer.toString(Bukkit.getOnlinePlayers().size()), cream))
                .append(Component.text("   |   ", red))
                .append(Component.text("Пинг: ", muted)
                        .append(Component.text(Math.max(0, player.getPing()) + " мс", cream)))
                .append(Component.text("\n"));
    }

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        Bukkit.getScheduler().runTaskTimer(this, this::refreshAll, 1L, 40L);
        getLogger().info("NovaTAB minimal UI enabled.");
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
        Component header = header();
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendPlayerListHeaderAndFooter(header, footer(player));
            player.playerListName(Component.text(player.getName(), TextColor.color(0xF2E4D5)));
        }
    }
}
