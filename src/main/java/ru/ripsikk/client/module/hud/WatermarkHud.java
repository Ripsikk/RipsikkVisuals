package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class WatermarkHud extends Module {
    public static final Identifier ID = Identifier.of(RipsikkClient.MOD_ID, "watermark");

    public WatermarkHud() {
        super("Watermark", Category.HUD);
        setEnabled(true);
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        Module m = RipsikkClient.MODULE_MANAGER.getModule(WatermarkHud.class);
        if (m == null || !m.isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        context.drawTextWithShadow(mc.textRenderer, "Ripsikk Visuals 1.0.0", 5, 5, 0xFFFFFF);
    }
}
