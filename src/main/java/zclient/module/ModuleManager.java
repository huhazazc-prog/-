package zclient.module;

import net.minecraft.client.util.math.MatrixStack;
import zclient.hud.InfoHud;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new InfoHud());
    }

    public List<Module> all() { return modules; }

    public void renderHud(MatrixStack matrices, float tickDelta) {
        for (Module m : modules) {
            if (m.isEnabled()) m.renderHud(matrices, tickDelta);
        }
    }
}
