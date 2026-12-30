package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Theme;

public class Tracers extends Module {
    public static Tracers INSTANCE;

    public Tracers() {
        super("Tracers", Category.RENDER);
        INSTANCE = this;
        setEnabled(true);
    }

    public static void renderWorld(WorldRenderContext context) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;

        Vec3d cam = context.worldState().cameraRenderState.pos;
        int color = Theme.getPrimary();

        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player) continue;
            Vec3d end = new Vec3d(p.getX(), p.getY() + p.getHeight() * 0.5, p.getZ()).subtract(cam);
            VertexConsumer vc = context.consumers().getBuffer(RenderLayers.LINES);

            context.matrices().push();
            MatrixStackEntryHelper.drawLine(context.matrices(), vc, 0f, 0f, 0f,
                    (float) end.x, (float) end.y, (float) end.z, color);
            context.matrices().pop();
        }
    }

    private static final class MatrixStackEntryHelper {
        static void drawLine(net.minecraft.client.util.math.MatrixStack matrices, VertexConsumer vc,
                             float x1, float y1, float z1, float x2, float y2, float z2, int color) {
            var e = matrices.peek();
            vc.vertex(e, x1, y1, z1).color(color).normal(e, 0f, 1f, 0f).lineWidth(2.0f);
            vc.vertex(e, x2, y2, z2).color(color).normal(e, 0f, 1f, 0f).lineWidth(2.0f);
        }
    }
}
