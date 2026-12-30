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
        super(x, y, 156, 50);
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        width = 156;
        height = 50;

        if (tickCounter == null) {
            context.fill(x, y, x + width, y + height, 0xCC121218);
            context.fill(x, y, x + 3, y + height, Theme.getPrimary());
            context.drawTextWithShadow(mc.textRenderer, "TargetHUD", x + 8, y + 6, 0xFFFFFFFF);
            return;
        }

        if (mc.player == null || !(mc.targetedEntity instanceof LivingEntity target)) {
            width = 0;
            height = 0;
            return;
        }

        context.fill(x, y, x + width, y + height, 0xCC121218);
        context.fill(x, y, x + 3, y + height, Theme.getPrimary());

        String name = target.getName().getString();
        String hpText = String.format("%.1f HP", target.getHealth());
        context.drawTextWithShadow(mc.textRenderer, name, x + 8, y + 4, 0xFFFFFFFF);
        context.drawTextWithShadow(mc.textRenderer, hpText, x + width - mc.textRenderer.getWidth(hpText) - 6, y + 4, Theme.getPrimary());

        float ratio = Math.max(0f, Math.min(1f, target.getHealth() / target.getMaxHealth()));
        context.fill(x + 8, y + 16, x + width - 6, y + 20, 0xFF2A2A33);
        context.fill(x + 8, y + 16, x + 8 + (int) ((width - 14) * ratio), y + 20, Theme.getPrimary());

        int ix = x + 8;
        int iy = y + 26;
        ix = drawSlot(context, mc, target.getMainHandStack(), ix, iy);
        ix = drawSlot(context, mc, target.getOffHandStack(), ix, iy);
        ix = drawSlot(context, mc, target.getEquippedStack(EquipmentSlot.HEAD), ix, iy);
        ix = drawSlot(context, mc, target.getEquippedStack(EquipmentSlot.CHEST), ix, iy);
        ix = drawSlot(context, mc, target.getEquippedStack(EquipmentSlot.LEGS), ix, iy);
        drawSlot(context, mc, target.getEquippedStack(EquipmentSlot.FEET), ix, iy);
    }

    private int drawSlot(DrawContext context, MinecraftClient mc, ItemStack stack, int x, int y) {
        if (stack == null || stack.isEmpty()) return x + 18;
        context.drawItem(stack, x, y);
        context.drawStackOverlay(mc.textRenderer, stack, x, y);
        return x + 18;
    }
}
