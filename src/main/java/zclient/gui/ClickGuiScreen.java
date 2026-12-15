package zclient.gui;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;
import zclient.ZClient;
import zclient.module.Category;
import zclient.module.Module;

import java.util.List;

public class ClickGuiScreen extends Screen {
    private static final int SIDE_W = 84;
    private static final int HEAD_H = 26;
    private static final int ROW_H = 22;

    private Category selected = Category.VISUAL;
    private int px, py, pw, ph;

    public ClickGuiScreen() {
        super(new LiteralText("ZClient"));
    }

    @Override
    protected void init() {
        pw = Math.min(width - 16, 340);
        ph = Math.min(height - 16, 190);
        px = (width - pw) / 2;
        py = (height - ph) / 2;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(MatrixStack m, int mx, int my, float delta) {
        fill(m, 0, 0, width, height, 0x60000000);

        fill(m, px, py, px + pw, py + ph, 0xE6080808);
        border(m, px, py, pw, ph, 0x40FFFFFF);
        fill(m, px, py, px + SIDE_W, py + ph, 0xFF000000);

        textRenderer.drawWithShadow(m, "ZClient", px + 10, py + 9, 0xFFFFFF);

        int y = py + HEAD_H + 4;
        for (Category c : Category.values()) {
            boolean sel = c == selected;
            if (sel) fill(m, px + 6, y, px + SIDE_W - 6, y + 18, 0x40FFFFFF);
            textRenderer.drawWithShadow(m, c.label, px + 14, y + 5, sel ? 0xFFFFFF : 0x909090);
            y += 22;
        }

        textRenderer.drawWithShadow(m, selected.label, px + SIDE_W + 12, py + 9, 0xFFFFFF);
        textRenderer.drawWithShadow(m, "X", px + pw - 14, py + 9, 0xFF6060);

        int rx = px + SIDE_W + 10;
        int rw = pw - SIDE_W - 20;
        int ry = py + HEAD_H + 4;
        List<Module> list = ZClient.modules.byCategory(selected);
        for (Module mod : list) {
            fill(m, rx, ry, rx + rw, ry + ROW_H - 4, 0x30FFFFFF);
            textRenderer.drawWithShadow(m, mod.name, rx + 8, ry + 5, 0xFFFFFF);

            int tx = rx + rw - 28;
            int ty = ry + 4;
            boolean on = mod.isEnabled();
            fill(m, tx, ty, tx + 20, ty + 10, on ? 0xFFFFFFFF : 0xFF404040);
            int kx = on ? tx + 11 : tx + 1;
            fill(m, kx, ty + 1, kx + 8, ty + 9, on ? 0xFF000000 : 0xFF909090);
            ry += ROW_H;
        }
        if (list.isEmpty()) {
            textRenderer.drawWithShadow(m, "Empty", rx + 8, ry + 5, 0x707070);
        }

        super.render(m, mx, my, delta);
    }

    private void border(MatrixStack m, int x, int y, int w, int h, int c) {
        fill(m, x, y, x + w, y + 1, c);
        fill(m, x, y + h - 1, x + w, y + h, c);
        fill(m, x, y, x + 1, y + h, c);
        fill(m, x + w - 1, y, x + w, y + h, c);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        if (mx >= px + pw - 24 && mx <= px + pw && my >= py && my <= py + HEAD_H) {
            onClose();
            return true;
        }

        int y = py + HEAD_H + 4;
        for (Category c : Category.values()) {
            if (mx >= px + 6 && mx < px + SIDE_W - 6 && my >= y && my < y + 18) {
                selected = c;
                return true;
            }
            y += 22;
        }

        int rx = px + SIDE_W + 10;
        int rw = pw - SIDE_W - 20;
        int ry = py + HEAD_H + 4;
        for (Module mod : ZClient.modules.byCategory(selected)) {
            if (mx >= rx && mx < rx + rw && my >= ry && my < ry + ROW_H - 4) {
                mod.toggle();
                return true;
            }
            ry += ROW_H;
        }

        boolean insidePanel = mx >= px && mx < px + pw && my >= py && my < py + ph;
        if (!insidePanel && mx < 90 && my < 22) {
            onClose();
            return true;
        }

        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (ZClient.openGui.matchesKey(keyCode, scanCode)) {
            onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
                }
