package zclient.module;

import net.minecraft.client.util.math.MatrixStack;

public abstract class Module {
    public final String name;
    private boolean enabled;

    protected Module(String name, boolean enabledByDefault) {
        this.name = name;
        this.enabled = enabledByDefault;
    }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean v) { enabled = v; }
    public void toggle() { enabled = !enabled; }

    public void renderHud(MatrixStack matrices, float tickDelta) {}
}
