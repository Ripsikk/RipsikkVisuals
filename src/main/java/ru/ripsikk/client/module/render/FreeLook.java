package ru.ripsikk.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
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
        if (mc.player == null || mc.getWindow() == null) return;

        boolean holdingAlt = InputUtil.isKeyPressed(mc.getWindow(), GLFW.GLFW_KEY_LEFT_ALT);
        boolean holdingF5 = InputUtil.isKeyPressed(mc.getWindow(), GLFW.GLFW_KEY_F5);
        boolean shouldActive = holdingAlt || holdingF5;

        if (shouldActive && !active) setActive(true);
        else if (!shouldActive && active) setActive(false);
    }
}
