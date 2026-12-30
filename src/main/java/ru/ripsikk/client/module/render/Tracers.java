package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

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

        // Камера в 1.21.11: worldState().cameraRenderState.pos
        Vec3d cam = context.worldState().cameraRenderState.pos;
        Vec3d start = new Vec3d(0, 0, 0);

        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player) continue;

            Vec3d end = new Vec3d(p.getX(), p.getY() + p.getHeight() * 0.5, p.getZ()).subtract(cam);
            // В 1.21.11 вместо getDebugLineStrip используется getLines()
            VertexConsumer vc = context.consumers().getBuffer(RenderLayer.getLines());
            int color = 0xCCFF00AA;

            context.matrices().push();
            var e = context.matrices().peek();
            vc.vertex(e, (float) start.x, (float) start.y, (float) start.z).color(color);
            vc.vertex(e, (float) end.x, (float) end.y, (float) end.z).color(color);
            context.matrices().pop();
        }
    }
}
