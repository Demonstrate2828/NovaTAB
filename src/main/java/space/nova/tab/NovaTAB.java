package space.nova.tab;

import net.kyori.adventure.key.Key;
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
    private static final Key NOVA_FONT = Key.key("nova", "default");

    private static final String TOP_LEFT = "\uE100";
    private static final String TOP_LINE = "\uE101";
    private static final String TOP_RIGHT = "\uE102";
    private static final String LEFT = "\uE103";
    private static final String RIGHT = "\uE104";
    private static final String BOTTOM_LEFT = "\uE105";
    private static final String BOTTOM_LINE = "\uE106";
    private static final String BOTTOM_RIGHT = "\uE107";
    private static final String FRAME_SPACE = "\uE108";
    private static final String ACCENT_LINE = "\uE109";

    private static final int FRAME_WIDTH = 32;

    private static Component glyph(String value) {
        return Component.text(value).font(NOVA_FONT);
    }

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

    private static Component topBorder() {
        return glyph(TOP_LEFT)
                .append(glyph(TOP_LINE.repeat(FRAME_WIDTH - 6)))
                .append(glyph(ACCENT_LINE.repeat(4)))
                .append(glyph(TOP_RIGHT));
    }

    private static Component titleLine() {
        int padding = 23;
        return glyph(LEFT)
                .append(glyph(FRAME_SPACE.repeat(padding)))
                .append(gradient("NOVA SMP"))
                .append(glyph(FRAME_SPACE.repeat(padding)))
                .append(glyph(RIGHT));
    }

    private static Component dividerLine() {
        return glyph(LEFT)
                .append(glyph(TOP_LINE.repeat(FRAME_WIDTH - 6)))
                .append(glyph(ACCENT_LINE.repeat(4)))
                .append(glyph(RIGHT));
    }

    private static Component bottomBorder() {
        return glyph(BOTTOM_LEFT)
                .append(glyph(BOTTOM_LINE.repeat(FRAME_WIDTH - 6)))
                .append(glyph(ACCENT_LINE.repeat(4)))
                .append(glyph(BOTTOM_RIGHT));
    }

    private static Component header() {
        return Component.text("\n")
                .append(topBorder())
                .append(Component.text("\n"))
                .append(titleLine())
                .append(Component.text("\n"))
                .append(dividerLine())
                .append(Component.text("\n"));
    }

    private static Component footer() {
        return Component.text("\n")
                .append(bottomBorder())
                .append(Component.text("\n"));
    }

    private static Component framedPlayerName(String name) {
        int padding = Math.max(0, 30 - (int) Math.ceil(name.length() * 0.75));
        return glyph(LEFT)
                .append(Component.text(name, TextColor.color(0xF2E4D5)))
                .append(glyph(FRAME_SPACE.repeat(padding)))
                .append(glyph(RIGHT));
    }

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        Bukkit.getScheduler().runTaskTimer(this, this::refreshAll, 1L, 40L);
        getLogger().info("NovaTAB framed UI enabled.");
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
        Component footer = footer();
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendPlayerListHeaderAndFooter(header, footer);
            player.playerListName(framedPlayerName(player.getName()));
        }
    }
}
