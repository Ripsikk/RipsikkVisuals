package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class KeystrokesHud extends Module {
    public static final Identifier ID = Identifier.of(RipsikkClient.MOD_ID, "keystrokes");

    public KeystrokesHud() {
        super("Keystrokes", Category.HUD);
        setEnabled(true);
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        Module self = RipsikkClient.MODULE_MANAGER.getModule(KeystrokesHud.class);
        if (self == null || !self.isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.currentScreen != null) return;

        int baseX = 10;
        int baseY = mc.getWindow().getScaledHeight() - 80;
        int size = 22;

        drawKey(context, mc, baseX + size, baseY, size, "W", GLFW.GLFW_KEY_W);
        drawKey(context, mc, baseX, baseY + size + 2, size, "A", GLFW.GLFW_KEY_A);
        drawKey(context, mc, baseX + size, baseY + size + 2, size, "S", GLFW.GLFW_KEY_S);
        drawKey(context, mc, baseX + size * 2, baseY + size + 2, size, "D", GLFW.GLFW_KEY_D);
    }

    private static void drawKey(DrawContext ctx, MinecraftClient mc, int x, int y, int s, String label, int key) {
        boolean pressed = InputUtil.isKeyPressed(mc.getWindow().getHandle(), key);
        int bg = pressed ? 0xCC00FFFF : 0x66000000;
        ctx.fill(x, y, x + s, y + s, bg);
        ctx.drawTextWithShadow(mc.textRenderer, label, x + s / 2 - 3, y + s / 2 - 4, 0xFFFFFF);
    }
}
