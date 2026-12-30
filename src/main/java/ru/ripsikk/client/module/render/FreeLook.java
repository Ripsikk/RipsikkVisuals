package ru.ripsikk.client.module.render;

import net.minecraft.client.MinecraftClient;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class FreeLook extends Module {
    public static FreeLook INSTANCE;
    public static float yaw, pitch;
    private boolean active;

    public FreeLook() {
        super("FreeLook", Category.WORLD_PVP);
        INSTANCE = this;
        setEnabled(true);
    }

    public static boolean isActive() {
        return INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.active;
    }

    public void setActive(boolean active) {
        this.active = active;
        if (active && MinecraftClient.getInstance().player != null) {
            yaw = MinecraftClient.getInstance().player.getYaw();
            pitch = MinecraftClient.getInstance().player.getPitch();
        }
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        // Активация по Left Alt (как в Pulse) или по F5, если включена опция
        boolean holdingAlt = net.minecraft.client.util.InputUtil.isKeyPressed(mc.getWindow(), org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_ALT);
        boolean holdingF5 = net.minecraft.client.util.InputUtil.isKeyPressed(mc.getWindow(), org.lwjgl.glfw.GLFW.GLFW_KEY_F5);
        boolean shouldActive = holdingAlt || holdingF5;

        if (shouldActive && !active) setActive(true);
        else if (!shouldActive && active) setActive(false);

        if (active && mc.mouse != null) {
            double sens = mc.options.getMouseSensitivity().getValue() * 0.15;
            yaw += (float) (mc.mouse.getDeltaX() * sens);
            pitch += (float) (mc.mouse.getDeltaY() * sens);
            pitch = Math.max(-90f, Math.min(90f, pitch));
        }
    }
}
