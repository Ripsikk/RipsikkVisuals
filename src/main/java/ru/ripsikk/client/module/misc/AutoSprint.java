package ru.ripsikk.client.module.misc;

import net.minecraft.client.MinecraftClient;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class AutoSprint extends Module {
    public AutoSprint() {
        super("AutoSprint", Category.MISC);
        setEnabled(true);
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.currentScreen == null) {
            if (mc.player.input != null && mc.player.input.playerInput.forward()) {
                mc.player.setSprinting(true);
            }
        }
    }
}
