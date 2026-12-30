package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

public class SelfHud extends HudElement {
    public SelfHud(int x, int y) {
        super(x, y, 36, 36);
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        width = 36;
        height = 36;

        if (tickCounter == null) {
            context.fill(x, y, x + width, y + height, 0xCC121218);
            context.fill(x, y, x + 3, y + height, Theme.getPrimary());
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
        context.drawTexture(RenderPipelines.GUI_TEXTURED, skin, x + 8, y + 8, 8, 8, 20, 20, 64, 64);
        context.drawTexture(RenderPipelines.GUI_TEXTURED, skin, x + 8, y + 8, 40, 8, 20, 20, 64, 64);
    }
}
