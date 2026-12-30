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
import ru.ripsikk.client.module.hud.Crosshair;
import ru.ripsikk.client.module.render.*;
import ru.ripsikk.client.util.ConfigManager;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.HudManager;

public class RipsikkClient implements ClientModInitializer {
    public static final String MOD_ID = "ripsikk";
    public static ModuleManager MODULE_MANAGER;
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        MODULE_MANAGER = new ModuleManager();
        MODULE_MANAGER.init();
        HudManager.init();
        ConfigManager.load();

        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "general"));
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ripsikk.gui", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
            MODULE_MANAGER.onTick();
        });

        for (HudElement el : HudManager.ELEMENTS) {
            HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT,
                    Identifier.of(MOD_ID, "hud_" + el.getClass().getSimpleName().toLowerCase()),
                    el::render);
        }

        WorldRenderEvents.AFTER_ENTITIES.register(TargetESP::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(JumpCircles::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(Tracers::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(BoxESP::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(Trail::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(HitEffect::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(DeathEffect::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(ChinaHat::renderWorld);
        WorldRenderEvents.AFTER_ENTITIES.register(BlockOverlay::renderWorld);
    }
}
