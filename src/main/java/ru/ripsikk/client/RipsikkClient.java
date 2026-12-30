package ru.ripsikk.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import ru.ripsikk.client.gui.ClickGuiScreen;
import ru.ripsikk.client.module.ModuleManager;
import ru.ripsikk.client.module.hud.CoordinatesHud;
import ru.ripsikk.client.module.hud.WatermarkHud;
import ru.ripsikk.client.module.render.TargetESP;

public class RipsikkClient implements ClientModInitializer {
    public static final String MOD_ID = "ripsikk";
    public static ModuleManager MODULE_MANAGER;
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        MODULE_MANAGER = new ModuleManager();
        MODULE_MANAGER.init();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ripsikk.gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.ripsikk"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
            MODULE_MANAGER.onTick();
        });

        // HUD-элементы
        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, WatermarkHud.ID, WatermarkHud::render);
        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, CoordinatesHud.ID, CoordinatesHud::render);

        // 3D-рендер в мире (кольца, сфера, ESP)
        WorldRenderEvents.AFTER_ENTITIES.register(TargetESP::renderWorld);
    }
}
