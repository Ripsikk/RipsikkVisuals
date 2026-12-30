package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

public class TargetHud extends HudElement {
    public TargetHud(int x, int y) {
        super(x, y, 180, 72);
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !(mc.targetedEntity instanceof LivingEntity target)) {
            width = 0;
            height = 0;
            return;
        }

        width = 190;
        height = 68;

        context.fill(x, y, x + width, y + height, 0xCC121218);
        context.fill(x, y, x + 3, y + height, Theme.getPrimary());

        // Ник + HP
        String name = target.getName().getString();
        String hpText = String.format("%.1f HP", target.getHealth());
        context.drawTextWithShadow(mc.textRenderer, name, x + 8, y + 6, 0xFFFFFFFF);
        context.drawTextWithShadow(mc.textRenderer, hpText, x + width - mc.textRenderer.getWidth(hpText) - 8, y + 6, Theme.getPrimary());

        // Полоска здоровья
        float ratio = Math.max(0f, Math.min(1f, target.getHealth() / target.getMaxHealth()));
        context.fill(x + 8, y + 20, x + width - 8, y + 25, 0xFF2A2A33);
        context.fill(x + 8, y + 20, x + 8 + (int) ((width - 16) * ratio), y + 25, Theme.getPrimary());

        // Руки и броня
        ItemStack main = target.getMainHandStack();
        ItemStack off = target.getOffHandStack();
        ItemStack head = target.getEquippedStack(EquipmentSlot.HEAD);
        ItemStack chest = target.getEquippedStack(EquipmentSlot.CHEST);
        ItemStack legs = target.getEquippedStack(EquipmentSlot.LEGS);
        ItemStack feet = target.getEquippedStack(EquipmentSlot.FEET);

        int ix = x + 8;
        int iy = y + 32;
        ix = drawSlot(context, mc, main, ix, iy);
        ix = drawSlot(context, mc, off, ix, iy);
        ix += 6;
        ix = drawSlot(context, mc, head, ix, iy);
        ix = drawSlot(context, mc, chest, ix, iy);
        ix = drawSlot(context, mc, legs, ix, iy);
        ix = drawSlot(context, mc, feet, ix, iy);
    }

    private int drawSlot(DrawContext context, MinecraftClient mc, ItemStack stack, int x, int y) {
        if (stack == null || stack.isEmpty()) return x + 18;
        context.drawItem(stack, x, y);
        context.drawItemInSlot(mc.textRenderer, stack, x, y);
        return x + 20;
    }
}
