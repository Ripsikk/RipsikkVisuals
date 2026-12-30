package ru.ripsikk.client.module.misc;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class Zoom extends Module {
    public static Zoom INSTANCE;
    private double oldFov = -1;

    public Zoom() {
        super("Zoom", Category.MISC);
        INSTANCE = this;
        setEnabled(true);
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options == null) return;
        boolean holding = InputUtil.isKeyPressed(mc.getWindow().getHandle(), GLFW.GLFW_KEY_C);
        if (holding && mc.currentScreen == null) {
            if (oldFov < 0) oldFov = mc.options.getFov().getValue();
            mc.options.getFov().setValue(25);
        } else if (oldFov >= 0) {
            mc.options.getFov().setValue((int) oldFov);
            oldFov = -1;
        }
    }
}
