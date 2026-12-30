package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.util.ColorUtil;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayListHud extends Module {
    public static final Identifier ID = Identifier.of(RipsikkClient.MOD_ID, "arraylist");

    public ArrayListHud() {
        super("ArrayList", Category.HUD);
        setEnabled(true);
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        Module self = RipsikkClient.MODULE_MANAGER.getModule(ArrayListHud.class);
        if (self == null || !self.isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        List<Module> active = RipsikkClient.MODULE_MANAGER.getModules().stream()
                .filter(Module::isEnabled)
                .sorted(Comparator.comparingInt(m -> -mc.textRenderer.getWidth(m.getName())))
                .collect(Collectors.toList());

        int y = 5;
        int screenW = mc.getWindow().getScaledWidth();
        int i = 0;
        for (Module m : active) {
            int w = mc.textRenderer.getWidth(m.getName());
            int x = screenW - w - 6;
            int color = ColorUtil.gradient(0xFF00FFFF, 0xFFFF00FF, (float) i / Math.max(1, active.size() - 1));
            context.fill(x - 3, y - 2, screenW - 2, y + 10, 0x66000000);
            context.drawTextWithShadow(mc.textRenderer, m.getName(), x, y, color);
            y += 12;
            i++;
        }
    }
}
