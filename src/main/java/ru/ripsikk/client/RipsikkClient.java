package ru.ripsikk.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import ru.ripsikk.client.gui.ClickGuiScreen;
import ru.ripsikk.client.module.ModuleManager;
import ru.ripsikk.client.module.hud.*;
import ru.ripsikk.client.module.render.*;
import ru.ripsikk.client.util.ConfigManager;

public class RipsikkClient implements ClientModInitializer {
    public static final String MOD_ID = "ripsikk";
    public static ModuleManager MODULE_MANAGER;
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        MODULE_MANAGER = new ModuleManager();
        MODULE_MANAGER.init();
        ConfigManager.load();

        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "general"));
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ripsikk.gui", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                ConfigManager.save();
                client.setScreen(new ClickGuiScreen());
            }
            MODULE_MANAGER.onTick();
        });

        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, WatermarkHud.ID, WatermarkHud::render);
        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, CoordinatesHud.ID, CoordinatesHud::render);
        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, ArrayListHud.ID, ArrayListHud::render);
        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, KeystrokesHud.ID, KeystrokesHud::render);
        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, TargetHud.ID, TargetHud::render);

        WorldRenderEvents.AFTER_ENTITIES.register(TargetESP::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(JumpCircles::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(Tracers::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(BoxESP::renderWorld);
    }
}
