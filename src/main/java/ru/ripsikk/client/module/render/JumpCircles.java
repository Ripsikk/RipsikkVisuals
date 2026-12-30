package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Render3DUtil;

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
            if (player == mc.player) continue;
            if (player.isOnGround() && player.isSneaking()) continue;

            Vec3d pos = new Vec3d(player.getX(), player.getY(), player.getZ()).subtract(cam).add(0, 0.05, 0);
            float radius = 0.6f + 0.1f * (float) Math.sin(time * 4 + player.getId());
            int color = 0x8800E5FF;

            // Исправлено: getLines() -> getDebugLineStrip(2.0)
            VertexConsumer vc = context.consumers().getBuffer(RenderLayer.getDebugLineStrip(2.0));
            Render3DUtil.ring(context.matrices(), vc, pos, radius, 40, color);
        }
    }
}
