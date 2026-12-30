package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.Theme;

public class Crosshair extends Module {
    public static final Crosshair INSTANCE = new Crosshair();

    public Crosshair() {
        super("Crosshair", Category.HUD);
        setEnabled(true);
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!INSTANCE.isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        int cx = mc.getWindow().getScaledWidth() / 2;
        int cy = mc.getWindow().getScaledHeight() / 2;
        int c = Theme.getPrimary();
        context.fill(cx - 1, cy - 6, cx + 1, cy - 2, c);
        context.fill(cx - 1, cy + 2, cx + 1, cy + 6, c);
        context.fill(cx - 6, cy - 1, cx - 2, cy + 1, c);
        context.fill(cx + 2, cy - 1, cx + 6, cy + 1, c);
        context.fill(cx - 1, cy - 1, cx + 1, cy + 1, 0xFFFFFFFF);
    }
}
