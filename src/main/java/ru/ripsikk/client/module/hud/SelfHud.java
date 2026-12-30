package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

public class SelfHud extends HudElement {
    public SelfHud(int x, int y) {
        super(x, y, 200, 76);
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity player = mc.player;
        if (player == null || !(mc.currentScreen instanceof ChatScreen)) {
            width = 0;
            height = 0;
            return;
        }

        width = 200;
        height = 76;

        context.fill(x, y, x + width, y + height, 0xCC121218);
        context.fill(x, y, x + 3, y + height, Theme.getPrimary());

        // Исправлено: получаем текстуру через getSkinTextures().texture()
        Identifier skin = player.getSkinTextures().texture();
        context.fill(x + 8, y + 8, x + 38, y + 38, Theme.accentBg());
        context.drawTexture(RenderPipelines.GUI_TEXTURED, skin, x + 10, y + 10, 8, 8, 26, 26, 64, 64);
        context.drawTexture(RenderPipelines.GUI_TEXTURED, skin, x + 10, y + 10, 40, 8, 26, 26, 64, 64);

        context.drawTextWithShadow(mc.textRenderer, player.getName().getString(), x + 44, y + 8, 0xFFFFFFFF);
        String hpText = String.format("%.1f HP", player.getHealth());
        context.drawTextWithShadow(mc.textRenderer, hpText, x + width - mc.textRenderer.getWidth(hpText) - 8, y + 8, Theme.getPrimary());

        float ratio = Math.max(0f, Math.min(1f, player.getHealth() / player.getMaxHealth()));
        context.fill(x + 44, y + 22, x + width - 8, y + 27, 0xFF2A2A33);
        context.fill(x + 44, y + 22, x + 44 + (int) ((width - 52) * ratio), y + 27, Theme.getPrimary());

        int ix = x + 44;
        int iy = y + 34;
        ix = drawSlot(context, mc, player.getMainHandStack(), ix, iy);
        ix = drawSlot(context, mc, player.getOffHandStack(), ix, iy);
        ix = drawSlot(context, mc, player.getEquippedStack(EquipmentSlot.HEAD), ix, iy);
        ix = drawSlot(context, mc, player.getEquippedStack(EquipmentSlot.CHEST), ix, iy);
        ix = drawSlot(context, mc, player.getEquippedStack(EquipmentSlot.LEGS), ix, iy);
        drawSlot(context, mc, player.getEquippedStack(EquipmentSlot.FEET), ix, iy);
    }

    private int drawSlot(DrawContext context, MinecraftClient mc, ItemStack stack, int x, int y) {
        if (stack == null || stack.isEmpty()) return x + 20;
        context.drawItem(stack, x, y);
        // Исправлено: используем перегрузку с 4 параметрами
        context.drawItemInSlot(mc.textRenderer, stack, x, y);
        return x + 22;
    }
}
