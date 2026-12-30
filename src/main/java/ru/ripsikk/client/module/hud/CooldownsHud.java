package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.item.ItemStack;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

public class CooldownsHud extends HudElement {
    public CooldownsHud(int x, int y) { super(x, y, 90, 90); }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        width = 90;
        height = 90;

        int ix = x;
        int iy = y;
        for (int i = 0; i < 36; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.isEmpty()) continue;
            if (mc.player.getItemCooldownManager().isCoolingDown(stack)) {
                float progress = mc.player.getItemCooldownManager().getCooldownProgress(stack, 0f);
                context.fill(ix, iy, ix + 18, iy + 18, 0xAA121218);
                context.fill(ix, iy + 16 - (int)(16 * progress), ix + 18, iy + 18, Theme.getPrimary());
                ix += 20;
                if (ix > x + 80) { ix = x; iy += 20; }
            }
        }
    }
}
