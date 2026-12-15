package zclient.module;

import net.minecraft.client.util.math.MatrixStack;

public abstract class Module {
    public final String name;
    public final Category category;
    private boolean enabled;

    protected Module(String name, Category category, boolean enabledByDefault) {
        this.name = name;
        this.category = category;
        this.enabled = enabledByDefault;
    }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean v) { enabled = v; }
    public void toggle() { enabled = !enabled; }

    public void renderHud(MatrixStack matrices, float tickDelta) {}
}
