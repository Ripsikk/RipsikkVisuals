package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Theme;

public class TargetESP extends Module {
    public static TargetESP INSTANCE;

    public TargetESP() {
        super("TargetESP", Category.RENDER);
        INSTANCE = this;
        setEnabled(true);
    }

    public static void renderWorld(WorldRenderContext context) {
        TargetESP m = INSTANCE;
        if (m == null || !m.isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.targetedEntity == null) return;

        Entity target = mc.targetedEntity;
        Vec3d camPos = context.worldState().cameraRenderState.pos;
        Vec3d targetPos = new Vec3d(target.getX(), target.getY(), target.getZ()).subtract(camPos);
        MatrixStack matrices = context.matrices();
        VertexConsumerProvider consumers = context.consumers();
        if (matrices == null || consumers == null) return;

        double time = System.currentTimeMillis() / 1000.0;
        float pulse = 1.0f + 0.15f * MathHelper.sin((float) (time * 3.0));
        float radius = 0.75f * pulse;

        int color = Theme.getPrimary();
        VertexConsumer ring = consumers.getBuffer(RenderLayers.LINES);
        drawRing(matrices, ring, targetPos.add(0, target.getHeight() * 0.5, 0), radius, 64, color);

        for (int i = 0; i < 3; i++) {
            double angle = time * 2.0 + i * (Math.PI * 2 / 3);
            double ox = Math.cos(angle) * 1.1;
            double oz = Math.sin(angle) * 1.1;
            Vec3d orbPos = targetPos.add(ox, target.getHeight() * 0.5 + 0.2, oz);
            VertexConsumer orb = consumers.getBuffer(RenderLayers.LINES);
            drawRing(matrices, orb, orbPos, 0.15f, 16, color);
        }
    }

    private static void drawRing(MatrixStack matrices, VertexConsumer consumer,
                                 Vec3d center, float radius, int segments, int color) {
        matrices.push();
        matrices.translate(center.x, center.y, center.z);
        MatrixStack.Entry entry = matrices.peek();

        for (int i = 0; i < segments; i++) {
            double a1 = Math.PI * 2 * i / segments;
            double a2 = Math.PI * 2 * (i + 1) / segments;
            float x1 = (float) (Math.cos(a1) * radius);
            float z1 = (float) (Math.sin(a1) * radius);
            float x2 = (float) (Math.cos(a2) * radius);
            float z2 = (float) (Math.sin(a2) * radius);

            consumer.vertex(entry, x1, 0f, z1).color(color)
                    .normal(entry, 0f, 1f, 0f).lineWidth(2.0f);
            consumer.vertex(entry, x2, 0f, z2).color(color)
                    .normal(entry, 0f, 1f, 0f).lineWidth(2.0f);
        }
        matrices.pop();
    }
}
