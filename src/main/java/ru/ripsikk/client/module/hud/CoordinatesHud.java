package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class CoordinatesHud extends Module {
    public static final Identifier ID = Identifier.of(RipsikkClient.MOD_ID, "coordinates");

    public CoordinatesHud() {
        super("Coordinates", Category.HUD);
        setEnabled(true);
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        Module m = RipsikkClient.MODULE_MANAGER.getModule(CoordinatesHud.class);
        if (m == null || !m.isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        String text = String.format("XYZ: %d, %d, %d",
                (int) mc.player.getX(), (int) mc.player.getY(), (int) mc.player.getZ());
        context.drawTextWithShadow(mc.textRenderer, text, 5, 20, 0xFFFFFF);
    }
}
