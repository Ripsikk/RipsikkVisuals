package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

public class SaturationHud extends HudElement {
    public SaturationHud(int x, int y) { super(x, y, 100, 20); }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        width = 100;
        height = 20;
        float sat = mc.player.getHungerManager().getSaturationLevel();
        context.fill(x, y, x + width, y + height, 0xCC121218);
        context.fill(x, y, x + 3, y + height, Theme.getPrimary());
        context.drawTextWithShadow(mc.textRenderer, String.format("Sat: %.1f", sat), x + 8, y + 5, 0xFFFFFFFF);
    }
}
