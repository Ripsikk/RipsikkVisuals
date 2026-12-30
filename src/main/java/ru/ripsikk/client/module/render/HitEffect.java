package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Render3DUtil;
import ru.ripsikk.client.util.Theme;

import java.util.ArrayList;
import java.util.List;

public class HitEffect extends Module {
    public static HitEffect INSTANCE;
    private boolean wasSwinging;
    private final List<Effect> effects = new ArrayList<>();

    private static class Effect {
        final Vec3d pos;
        final long start;
        final int color;
        Effect(Vec3d pos, long start, int color) { this.pos = pos; this.start = start; this.color = color; }
    }

    public HitEffect() {
        super("HitEffect", Category.RENDER);
        INSTANCE = this;
        setEnabled(true);
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        boolean swinging = mc.player.handSwinging;
        if (swinging && !wasSwinging && mc.targetedEntity != null) {
            Vec3d pos = new Vec3d(mc.targetedEntity.getX(),
                    mc.targetedEntity.getY() + mc.targetedEntity.getHeight() * 0.5,
                    mc.targetedEntity.getZ());
            effects.add(new Effect(pos, System.currentTimeMillis(), Theme.getPrimary()));
        }
        wasSwinging = swinging;
        effects.removeIf(e -> System.currentTimeMillis() - e.start > 800);
    }

    public static void renderWorld(WorldRenderContext context) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;
        Vec3d cam = context.worldState().cameraRenderState.pos;
        long now = System.currentTimeMillis();
        VertexConsumer vc = context.consumers().getBuffer(RenderLayers.LINES);
        for (Effect e : INSTANCE.effects) {
            float t = (now - e.start) / 800f;
            float r = 1.2f * t;
            int alpha = (int) (0xCC * (1 - t));
            if (alpha <= 0) continue;
            Render3DUtil.ring(context.matrices(), vc, e.pos.subtract(cam), r, 32, Theme.withAlpha(e.color, alpha));
        }
    }
}
