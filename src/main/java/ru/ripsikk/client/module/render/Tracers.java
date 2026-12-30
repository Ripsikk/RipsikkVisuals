package ru.ripsikk.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Render3DUtil;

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

        Vec3d cam = context.camera().getPos();
        Vec3d start = new Vec3d(0, 0, 0); // от камеры в мировых координатах

        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player) continue;
            Vec3d end = p.getPos().subtract(cam).add(0, p.getHeight() * 0.5, 0);
            VertexConsumer vc = context.consumers().getBuffer(RenderLayer.getLines());
            int color = 0xCCFF00AA;
            // простая линия через 2 точки
            context.matrixStack().push();
            var e = context.matrixStack().peek();
            vc.vertex(e, (float) start.x, (float) start.y, (float) start.z).color(color);
            vc.vertex(e, (float) end.x, (float) end.y, (float) end.z).color(color);
            context.matrixStack().pop();
        }
    }
}
