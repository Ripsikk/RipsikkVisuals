package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Render3DUtil;

public class BoxESP extends Module {
    public static BoxESP INSTANCE;

    public BoxESP() {
        super("BoxESP", Category.RENDER);
        INSTANCE = this;
        setEnabled(true);
    }

    public static void renderWorld(WorldRenderContext context) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;

        Vec3d cam = context.worldState().cameraRenderState.pos;

        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player) continue;

            Box box = p.getBoundingBox().offset(-cam.x, -cam.y, -cam.z).expand(0.05);
            // Исправлено: getLines() -> getDebugLineStrip(2.0)
            VertexConsumer vc = context.consumers().getBuffer(RenderLayer.getDebugLineStrip(2.0));
            Render3DUtil.box(context.matrices(), vc,
                    new Vec3d(box.minX, box.minY, box.minZ),
                    new Vec3d(box.maxX, box.maxY, box.maxZ),
                    0xFF00FFCC);
        }
    }
}
