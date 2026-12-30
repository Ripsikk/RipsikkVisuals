package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Theme;

public class ChinaHat extends Module {
    public static ChinaHat INSTANCE;
    public ChinaHat() { super("ChinaHat", Category.VISUALS); INSTANCE = this; setEnabled(true); }

    public static void renderWorld(WorldRenderContext context) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        Vec3d cam = context.worldState().cameraRenderState.pos;
        Vec3d pos = new Vec3d(mc.player.getX(), mc.player.getY() + mc.player.getHeight() + 0.15, mc.player.getZ()).subtract(cam);
        VertexConsumer vc = context.consumers().getBuffer(RenderLayers.LINES);
        MatrixStack matrices = context.matrices();
        int color = Theme.getPrimary();

        matrices.push();
        matrices.translate(pos.x, pos.y, pos.z);
        MatrixStack.Entry e = matrices.peek();
        float r = 0.35f, h = 0.25f;
        for (int i = 0; i < 32; i++) {
            double a1 = Math.PI * 2 * i / 32;
            double a2 = Math.PI * 2 * (i + 1) / 32;
            float x1 = (float)(Math.cos(a1) * r), z1 = (float)(Math.sin(a1) * r);
            float x2 = (float)(Math.cos(a2) * r), z2 = (float)(Math.sin(a2) * r);
            vc.vertex(e, x1, 0, z1).color(color).normal(e, 0f, 1f, 0f).lineWidth(2f);
            vc.vertex(e, x2, 0, z2).color(color).normal(e, 0f, 1f, 0f).lineWidth(2f);
            vc.vertex(e, x1, 0, z1).color(color).normal(e, 0f, 1f, 0f).lineWidth(2f);
            vc.vertex(e, 0, h, 0).color(color).normal(e, 0f, 1f, 0f).lineWidth(2f);
        }
        matrices.pop();
    }
}
