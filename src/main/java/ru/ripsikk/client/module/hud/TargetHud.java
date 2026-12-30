package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class TargetHud extends Module {
    public static final Identifier ID = Identifier.of(RipsikkClient.MOD_ID, "targethud");

    public TargetHud() {
        super("TargetHUD", Category.HUD);
        setEnabled(true);
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        Module self = RipsikkClient.MODULE_MANAGER.getModule(TargetHud.class);
        if (self == null || !self.isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.targetedEntity == null) return;

        if (!(mc.targetedEntity instanceof LivingEntity target)) return;

        int x = 20, y = 100;
        int w = 140, h = 42;
        context.fill(x, y, x + w, y + h, 0xCC151515);

        // Рамка через fill (drawBorder в 1.21.11 удалён)
        context.fill(x, y, x + w, y + 1, 0xFF00FFFF);
        context.fill(x, y + h - 1, x + w, y + h, 0xFF00FFFF);
        context.fill(x, y, x + 1, y + h, 0xFF00FFFF);
        context.fill(x + w - 1, y, x + w, y + h, 0xFF00FFFF);

        context.drawTextWithShadow(mc.textRenderer, target.getName().getString(), x + 6, y + 6, 0xFFFFFF);

        float hp = target.getHealth() / target.getMaxHealth();
        context.fill(x + 6, y + 22, x + w - 6, y + 30, 0xFF333333);
        context.fill(x + 6, y + 22, x + 6 + (int) ((w - 12) * hp), y + 30, 0xFF00FF88);
        context.drawTextWithShadow(mc.textRenderer, String.format("%.1f HP", target.getHealth()),
                x + 6, y + 31, 0xFFCCCCCC);
    }
}
