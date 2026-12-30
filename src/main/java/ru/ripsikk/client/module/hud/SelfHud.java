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
        super(x, y, 180, 60);
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        width = 180;
        height = 60;

        if (tickCounter == null) {
            context.fill(x, y, x + width, y + height, 0xCC121218);
            context.fill(x, y, x + 3, y + height, Theme.getPrimary());
            context.drawTextWithShadow(mc.textRenderer, "SelfHUD", x + 8, y + 6, 0xFFFFFFFF);
            return;
        }

        ClientPlayerEntity player = mc.player;
        if (player == null || !(mc.currentScreen instanceof ChatScreen)) {
            width = 0;
            height = 0;
            return;
        }

        context.fill(x, y, x + width, y + height, 0xCC121218);
        context.fill(x, y, x + 3, y + height, Theme.getPrimary());

        Identifier skin = player.getSkin().body().texturePath();
        context.fill(x + 8, y + 8, x + 32, y + 32, Theme.accentBg());
        context.drawTexture(RenderPipelines.GUI_TEXTURED, skin, x + 10, y + 10, 8, 8, 20, 20, 64, 64);
        context.drawTexture(RenderPipelines.GUI_TEXTURED, skin, x + 10, y + 10, 40, 8, 20, 20, 64, 64);

        context.drawTextWithShadow(mc.textRenderer, player.getName().getString(), x + 38, y + 6, 0xFFFFFFFF);
        String hpText = String.format("%.1f HP", player.getHealth());
        context.drawTextWithShadow(mc.textRenderer, hpText, x + width - mc.textRenderer.getWidth(hpText) - 6, y + 6, Theme.getPrimary());

        float ratio = Math.max(0f, Math.min(1f, player.getHealth() / player.getMaxHealth()));
        context.fill(x + 38, y + 18, x + width - 6, y + 22, 0xFF2A2A33);
        context.fill(x + 38, y + 18, x + 38 + (int) ((width - 44) * ratio), y + 22, Theme.getPrimary());

        int ix = x + 38;
        int iy = y + 28;
        ix = drawSlot(context, mc, player.getMainHandStack(), ix, iy);
        ix = drawSlot(context, mc, player.getOffHandStack(), ix, iy);
        ix = drawSlot(context, mc, player.getEquippedStack(EquipmentSlot.HEAD), ix, iy);
        ix = drawSlot(context, mc, player.getEquippedStack(EquipmentSlot.CHEST), ix, iy);
        ix = drawSlot(context, mc, player.getEquippedStack(EquipmentSlot.LEGS), ix, iy);
        drawSlot(context, mc, player.getEquippedStack(EquipmentSlot.FEET), ix, iy);
    }

    private int drawSlot(DrawContext context, MinecraftClient mc, ItemStack stack, int x, int y) {
        if (stack == null || stack.isEmpty()) return x + 18;
        context.drawItem(stack, x, y);
        context.drawStackOverlay(mc.textRenderer, stack, x, y);
        return x + 18;
    }
}
