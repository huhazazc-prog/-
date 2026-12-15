package zclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.math.MatrixStack;
import zclient.module.Module;

public class InfoHud extends Module {
    private static final int X = 4;
    private static final int Y = 20;

    public InfoHud() {
        super("Info HUD", true);
    }

    @Override
    public void renderHud(MatrixStack matrices, float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        String xyz = String.format("XYZ: %.1f %.1f %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
        String ping = "Ping: " + getPing(mc) + " ms";

        int w = Math.max(mc.textRenderer.getWidth(xyz), mc.textRenderer.getWidth(ping)) + 8;
        int h = 2 * 10 + 6;

        DrawableHelper.fill(matrices, X, Y, X + w, Y + h, 0x90000000);
        mc.textRenderer.drawWithShadow(matrices, xyz, X + 4, Y + 4, 0xFFFFFF);
        mc.textRenderer.drawWithShadow(matrices, ping, X + 4, Y + 14, 0xFFFFFF);
    }

    private int getPing(MinecraftClient mc) {
        if (mc.getNetworkHandler() == null) return 0;
        PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
        return e == null ? 0 : e.getLatency();
    }
}
