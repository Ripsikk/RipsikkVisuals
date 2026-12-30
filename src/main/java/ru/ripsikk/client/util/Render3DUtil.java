package ru.ripsikk.client.util;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public final class Render3DUtil {
    private Render3DUtil() {}

    public static void ring(MatrixStack matrices, VertexConsumer consumer, Vec3d center,
                            float radius, int segments, int color) {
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
            consumer.vertex(entry, x1, 0f, z1).color(color).normal(entry, 0f, 1f, 0f).lineWidth(2.0f);
            consumer.vertex(entry, x2, 0f, z2).color(color).normal(entry, 0f, 1f, 0f).lineWidth(2.0f);
        }
        matrices.pop();
    }

    public static void box(MatrixStack matrices, VertexConsumer consumer,
                           Vec3d min, Vec3d max, int color) {
        matrices.push();
        MatrixStack.Entry e = matrices.peek();
        float x1 = (float) min.x, y1 = (float) min.y, z1 = (float) min.z;
        float x2 = (float) max.x, y2 = (float) max.y, z2 = (float) max.z;
        float[][] p = {
                {x1,y1,z1},{x2,y1,z1},{x2,y1,z2},{x1,y1,z2},
                {x1,y2,z1},{x2,y2,z1},{x2,y2,z2},{x1,y2,z2}
        };
        int[][] edges = {
                {0,1},{1,2},{2,3},{3,0},
                {4,5},{5,6},{6,7},{7,4},
                {0,4},{1,5},{2,6},{3,7}
        };
        for (int[] edge : edges) {
            float[] a = p[edge[0]];
            float[] b = p[edge[1]];
            consumer.vertex(e, a[0], a[1], a[2]).color(color).normal(e, 0f, 1f, 0f).lineWidth(2.0f);
            consumer.vertex(e, b[0], b[1], b[2]).color(color).normal(e, 0f, 1f, 0f).lineWidth(2.0f);
        }
        matrices.pop();
    }

    public static void sphere(MatrixStack matrices, VertexConsumer consumer, Vec3d center,
                              float radius, int slices, int stacks, int color) {
        matrices.push();
        matrices.translate(center.x, center.y, center.z);
        MatrixStack.Entry e = matrices.peek();
        for (int i = 0; i < stacks; i++) {
            float lat1 = (float) (Math.PI * i / stacks);
            float lat2 = (float) (Math.PI * (i + 1) / stacks);
            for (int j = 0; j < slices; j++) {
                float lon1 = (float) (2 * Math.PI * j / slices);
                float x1 = (float) (Math.sin(lat1) * Math.cos(lon1) * radius);
                float y1 = (float) (Math.cos(lat1) * radius);
                float z1 = (float) (Math.sin(lat1) * Math.sin(lon1) * radius);
                float x2 = (float) (Math.sin(lat2) * Math.cos(lon1) * radius);
                float y2 = (float) (Math.cos(lat2) * radius);
                float z2 = (float) (Math.sin(lat2) * Math.sin(lon1) * radius);
                consumer.vertex(e, x1, y1, z1).color(color).normal(e, 0f, 1f, 0f).lineWidth(2.0f);
                consumer.vertex(e, x2, y2, z2).color(color).normal(e, 0f, 1f, 0f).lineWidth(2.0f);
            }
        }
        matrices.pop();
    }
}
