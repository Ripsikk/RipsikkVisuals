package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Render3DUtil;
import ru.ripsikk.client.util.Theme;

public class JumpCircles extends Module {
    public static JumpCircles INSTANCE;

    public JumpCircles() {
        super("JumpCircles", Category.RENDER);
        INSTANCE = this;
        setEnabled(true);
    }

    public static void renderWorld(WorldRenderContext context) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;

        Vec3d cam = context.worldState().cameraRenderState.pos;
        double time = System.currentTimeMillis() / 1000.0;

        for (PlayerEntity player : mc.world.getPlayers()) {
            if (player.isOnGround()) continue;
            Vec3d pos = new Vec3d(player.getX(), player.getY(), player.getZ()).subtract(cam).add(0, 0.05, 0);
            for (int i = 0; i < 3; i++) {
                float radius = 0.4f + i * 0.25f + 0.05f * (float) Math.sin(time * 4 + i);
                int alpha = Math.max(0x22, 0xAA - i * 0x30);
                int color = Theme.withAlpha(Theme.getPrimary(), alpha);
                VertexConsumer vc = context.consumers().getBuffer(RenderLayers.LINES);
                Render3DUtil.ring(context.matrices(), vc, pos, radius, 40, color);
            }
        }
    }
}
