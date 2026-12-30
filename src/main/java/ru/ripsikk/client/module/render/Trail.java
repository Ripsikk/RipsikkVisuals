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

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Trail extends Module {
    public static Trail INSTANCE;
    private final Deque<Vec3d> points = new ArrayDeque<>();

    public Trail() {
        super("Trail", Category.RENDER);
        INSTANCE = this;
        setEnabled(true);
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        Vec3d p = new Vec3d(mc.player.getX(), mc.player.getY() + 0.1, mc.player.getZ());
        if (points.isEmpty() || points.peekLast().distanceTo(p) > 0.05) {
            points.addLast(p);
            if (points.size() > 30) points.removeFirst();
        }
    }

    public static void renderWorld(WorldRenderContext context) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || INSTANCE.points.size() < 2) return;

        Vec3d cam = context.worldState().cameraRenderState.pos;
        List<Vec3d> list = new ArrayList<>(INSTANCE.points);
        VertexConsumer vc = context.consumers().getBuffer(RenderLayers.LINES);
        int base = Theme.getPrimary();

        for (int i = 1; i < list.size(); i++) {
            Vec3d a = list.get(i - 1).subtract(cam);
            Vec3d b = list.get(i).subtract(cam);
            int alpha = 0x22 + (int) (0xCC * ((float) i / list.size()));
            int color = Theme.withAlpha(base, alpha);
            MatrixStack.Entry e = context.matrices().peek();
            vc.vertex(e, (float) a.x, (float) a.y, (float) a.z).color(color).normal(e, 0f, 1f, 0f).lineWidth(2.0f);
            vc.vertex(e, (float) b.x, (float) b.y, (float) b.z).color(color).normal(e, 0f, 1f, 0f).lineWidth(2.0f);
        }
    }
}
