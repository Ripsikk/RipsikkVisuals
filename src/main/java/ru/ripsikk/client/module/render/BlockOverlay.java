package ru.ripsikk.client.module.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Render3DUtil;
import ru.ripsikk.client.util.Theme;

public class BlockOverlay extends Module {
    public static BlockOverlay INSTANCE;
    public BlockOverlay() { super("BlockOverlay", Category.VISUALS); INSTANCE = this; setEnabled(true); }

    public static void renderWorld(WorldRenderContext context) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.crosshairTarget == null) return;
        if (!(mc.crosshairTarget instanceof BlockHitResult bhr)) return;
        BlockPos pos = bhr.getBlockPos();
        Vec3d cam = context.worldState().cameraRenderState.pos;
        Box box = new Box(pos).offset(-cam.x, -cam.y, -cam.z).expand(0.002);
        VertexConsumer vc = context.consumers().getBuffer(RenderLayers.LINES);
        Render3DUtil.box(context.matrices(), vc,
                new Vec3d(box.minX, box.minY, box.minZ),
                new Vec3d(box.maxX, box.maxY, box.maxZ), Theme.getPrimary());
    }
}
