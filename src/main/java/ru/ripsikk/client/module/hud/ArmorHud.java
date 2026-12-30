package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

public class ArmorHud extends HudElement {
    public ArmorHud(int x, int y) { super(x, y, 80, 80); }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        width = 80;
        height = 80;

        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int iy = y;
        for (EquipmentSlot slot : slots) {
            ItemStack stack = mc.player.getEquippedStack(slot);
            if (stack.isEmpty()) continue;
            context.drawItem(stack, x, iy);
            context.drawStackOverlay(mc.textRenderer, stack, x, iy);
            iy += 20;
        }
    }
}
