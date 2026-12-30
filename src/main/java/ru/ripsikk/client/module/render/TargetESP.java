package ru.ripsikk.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class TargetESP extends Module {
    public static TargetESP INSTANCE;

    public TargetESP() {
        super("TargetESP", Category.RENDER);
        INSTANCE = this;
        setEnabled(true);
    }

    public static void renderWorld(net.minecraft.client.render.WorldRenderContext context) {
        TargetESP m = INSTANCE;
        if (m == null || !m.isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        Entity target = mc.targetedEntity;
        if (target == null) return;

        Vec3d camPos = context.camera().getPos();
        Vec3d targetPos = target.getPos().subtract(camPos);
        MatrixStack matrices = context.matrixStack();
        VertexConsumerProvider consumers = context.consumers();

        if (matrices == null || consumers == null) return;

        double time = Util.getMillis() / 1000.0;

        // --- Кольцо (Target ESP) ---
        float pulse = 1.0f + 0.15f * MathHelper.sin((float) (time * 3.0));
        float radius = 0.65f * pulse;
        int color = 0xFF00FFFF;

        VertexConsumer ring = consumers.getBuffer(RenderLayer.getLines());
        drawRing(matrices, ring, targetPos, radius, 64, color);

        // --- Сфера (Hit Bubble) ---
        VertexConsumer sphere = consumers.getBuffer(RenderLayer.getDebugFilledBox());
        drawSphere(matrices, sphere, targetPos, 0.35f, 0xFFAA00FF);

        // --- Вращающиеся орбы ---
        for (int i = 0; i < 3; i++) {
            double angle = time * 2.0 + i * (Math.PI * 2 / 3);
            double ox = Math.cos(angle) * 1.2;
            double oz = Math.sin(angle) * 1.2;
            Vec3d orbPos = targetPos.add(ox, 0.2, oz);
            VertexConsumer orb = consumers.getBuffer(RenderLayer.getDebugFilledBox());
            drawSphere(matrices, orb, orbPos, 0.08f, 0xFFFFFF00);
        }
    }

    private static void drawRing(MatrixStack matrices, VertexConsumer consumer,
                                 Vec3d center, float radius, int segments, int color) {
        matrices.push();
        matrices.translate(center.x, center.y, center.z);
        MatrixStack.Entry entry = matrices.peek();

        for (int i = 0; i < segments; i++) {
            double a1 = (Math.PI * 2 * i) / segments;
            double a2 = (Math.PI * 2 * (i + 1)) / segments;
            float x1 = (float) (Math.cos(a1) * radius);
            float z1 = (float) (Math.sin(a1) * radius);
            float x2 = (float) (Math.cos(a2) * radius);
            float z2 = (float) (Math.sin(a2) * radius);

            consumer.vertex(entry, x1, 0, z1).color(color);
            consumer.vertex(entry, x2, 0, z2).color(color);
        }
        matrices.pop();
    }

    private static void drawSphere(MatrixStack matrices, VertexConsumer consumer,
                                   Vec3d center, float radius, int color) {
        matrices.push();
        matrices.translate(center.x, center.y, center.z);
        MatrixStack.Entry entry = matrices.peek();

        int stacks = 8;
        int slices = 12;
        for (int i = 0; i < stacks; i++) {
            float lat1 = (float) Math.PI * i / stacks;
            float lat2 = (float) Math.PI * (i + 1) / stacks;
            for (int j = 0; j < slices; j++) {
                float lon1 = (float) (2 * Math.PI * j / slices);
                float lon2 = (float) (2 * Math.PI * (j + 1) / slices);

                float x1 = (float) (Math.sin(lat1) * Math.cos(lon1) * radius);
                float y1 = (float) (Math.cos(lat1) * radius);
                float z1 = (float) (Math.sin(lat1) * Math.sin(lon1) * radius);

                float x2 = (float) (Math.sin(lat2) * Math.cos(lon1) * radius);
                float y2 = (float) (Math.cos(lat2) * radius);
                float z2 = (float) (Math.sin(lat2) * Math.sin(lon1) * radius);

                consumer.vertex(entry, x1, y1, z1).color(color);
                consumer.vertex(entry, x2, y2, z2).color(color);
            }
        }
        matrices.pop();
    }
}
