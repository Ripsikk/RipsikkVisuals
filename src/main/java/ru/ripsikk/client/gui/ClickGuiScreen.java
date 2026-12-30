package ru.ripsikk.client.gui;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.module.ModuleManager;

public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() {
        super(Text.literal("Ripsikk Visuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // В 1.21.11 renderBackground уже вызывается автоматически, поэтому
        // рисуем только затемнение вручную, без блюра.
        context.fill(0, 0, this.width, this.height, 0x88000000);

        ModuleManager manager = RipsikkClient.MODULE_MANAGER;
        int x = 20, y = 20, width = 160, rowHeight = 18;
        int height = 20 + manager.getModules().size() * rowHeight;

        context.fill(x, y, x + width, y + height, 0xCC1E1E1E);
        context.fill(x, y, x + width, y + 1, 0xFF5A5A5A);
        context.fill(x, y + height - 1, x + width, y + height, 0xFF5A5A5A);
        context.fill(x, y, x + 1, y + height, 0xFF5A5A5A);
        context.fill(x + width - 1, y, x + width, y + height, 0xFF5A5A5A);

        context.drawTextWithShadow(this.textRenderer, "Ripsikk Visuals", x + 5, y + 5, 0xFFFFFF);

        int rowY = y + 20;
        for (Module module : manager.getModules()) {
            int color = module.isEnabled() ? 0xFF00FF00 : 0xFFAAAAAA;
            context.drawTextWithShadow(this.textRenderer,
                    (module.isEnabled() ? "[ON] " : "[OFF] ") + module.getName(),
                    x + 8, rowY + 3, color);
            rowY += rowHeight;
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        ModuleManager manager = RipsikkClient.MODULE_MANAGER;
        int x = 20, y = 40, rowHeight = 18;
        int index = (int) ((click.y() - y) / rowHeight);
        if (click.x() >= x && click.x() <= x + 160 && index >= 0 && index < manager.getModules().size()) {
            manager.getModules().get(index).toggle();
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
