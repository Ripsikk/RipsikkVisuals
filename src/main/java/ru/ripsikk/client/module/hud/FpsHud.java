package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

public class FpsHud extends HudElement {
    public FpsHud(int x, int y) {
        super(x, y, 82, 20);
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        String text = mc.getCurrentFps() + " FPS";
        int tw = mc.textRenderer.getWidth(text);
        width = tw + 18;
        height = 18;

        context.fill(x, y, x + width, y + height, 0xCC121218);
        context.fill(x, y, x + 3, y + height, Theme.getPrimary());
        context.drawTextWithShadow(mc.textRenderer, text, x + 10, y + 5, 0xFFFFFFFF);
    }
}
