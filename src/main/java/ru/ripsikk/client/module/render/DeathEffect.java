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

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class DeathEffect extends Module {
    public static DeathEffect INSTANCE;
    private final Set<UUID> dead = new HashSet<>();
    private final List<Effect> effects = new ArrayList<>();

    private static class Effect {
        final Vec3d pos;
        final long start;
        final int color;
        Effect(Vec3d pos, long start, int color) { this.pos = pos; this.start = start; this.color = color; }
    }

    public DeathEffect() {
        super("DeathEffect", Category.WORLD_PVP);
        INSTANCE = this;
        setEnabled(true);
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;
        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player) continue;
            boolean isDead = p.isDead() || p.getHealth() <= 0;
            if (isDead && dead.add(p.getUuid())) {
                effects.add(new Effect(new Vec3d(p.getX(), p.getY() + p.getHeight() * 0.5, p.getZ()),
                        System.currentTimeMillis(), Theme.getPrimary()));
            } else if (!isDead) {
                dead.remove(p.getUuid());
            }
        }
        effects.removeIf(e -> System.currentTimeMillis() - e.start > 1500);
    }

    public static void renderWorld(WorldRenderContext context) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;
        Vec3d cam = context.worldState().cameraRenderState.pos;
        long now = System.currentTimeMillis();
        VertexConsumer vc = context.consumers().getBuffer(RenderLayers.LINES);

        for (Effect e : INSTANCE.effects) {
            float t = (now - e.start) / 1500f;
            Vec3d center = e.pos.subtract(cam);
            int alpha = (int) (0xDD * (1 - t));
            if (alpha <= 0) continue;

            // Расходящиеся сферы (взрыв)
            for (int i = 0; i < 4; i++) {
                float radius = (0.3f + i * 0.5f) * t * 2.2f;
                int col = Theme.withAlpha(e.color, Math.max(0, alpha - i * 0x20));
                Render3DUtil.sphere(context.matrices(), vc, center, radius, 16, 10, col);
            }
        }
    }
}
