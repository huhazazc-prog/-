
package zclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import zclient.module.Category;
import zclient.module.Module;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class InfoHud extends Module {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");

    public InfoHud() {
        super("Info HUD", Category.VISUAL, true);
    }

    @Override
    public void renderHud(MatrixStack m, float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        int x = 4;
        int y = 4;
        x += chip(m, mc, "ZClient", x, y) + 3;
        x += chip(m, mc, getPing(mc) + " ms", x, y) + 3;
        chip(m, mc, LocalTime.now().format(TIME), x, y);

        String xyz = MathHelper.floor(mc.player.getX()) + " / "
                + MathHelper.floor(mc.player.getY()) + " / "
                + MathHelper.floor(mc.player.getZ());
        chip(m, mc, xyz, 4, y + 17);
    }

    private int chip(MatrixStack m, MinecraftClient mc, String text, int x, int y) {
        int w = mc.textRenderer.getWidth(text) + 10;
        DrawableHelper.fill(m, x, y, x + w, y + 14, 0xA0000000);
        mc.textRenderer.drawWithShadow(m, text, x + 5, y + 3, 0xFFFFFF);
        return w;
    }

    private int getPing(MinecraftClient mc) {
        if (mc.getNetworkHandler() == null) return 0;
        PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
        return e == null ? 0 : e.getLatency();
    }
}
