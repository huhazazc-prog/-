package zclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import zclient.module.ModuleManager;

public class ZClient implements ClientModInitializer {
    public static ModuleManager modules;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        HudRenderCallback.EVENT.register((matrices, tickDelta) -> modules.renderHud(matrices, tickDelta));
    }
}
