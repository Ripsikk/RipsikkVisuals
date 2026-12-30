package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

public class StreamerModeHud extends HudElement {
    public StreamerModeHud(int x, int y) { super(x, y, 110, 20); }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        width = 110;
        height = 20;
        context.fill(x, y, x + width, y + height, 0xCC121218);
        context.fill(x, y, x + 3, y + height, Theme.getPrimary());
        context.drawTextWithShadow(mc.textRenderer, "Streamer Mode", x + 8, y + 5, 0xFFFFFFFF);
    }
}
