package zclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import zclient.gui.ClickGuiScreen;
import zclient.module.ModuleManager;

public class ZClient implements ClientModInitializer {
    public static ModuleManager modules;
    public static KeyBinding openGui;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();

        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "ClickGUI", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, "ZClient"));

        HudRenderCallback.EVENT.register((matrices, tickDelta) -> modules.renderHud(matrices, tickDelta));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) {
                if (client.currentScreen == null) {
                    client.openScreen(new ClickGuiScreen());
                }
            }
        });
    }
}
