package ru.ripsikk.client.gui;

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
        this.renderBackground(context, mouseX, mouseY, delta);

        ModuleManager manager = RipsikkClient.MODULE_MANAGER;
        int x = 20;
        int y = 20;
        int width = 160;
        int rowHeight = 18;

        context.fill(x, y, x + width, y + 20 + manager.getModules().size() * rowHeight, 0xCC1E1E1E);
        context.drawBorder(x, y, width, 20 + manager.getModules().size() * rowHeight, 0xFF5A5A5A);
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
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        ModuleManager manager = RipsikkClient.MODULE_MANAGER;
        int x = 20;
        int y = 40;
        int rowHeight = 18;

        int index = (int) ((mouseY - y) / rowHeight);
        if (mouseX >= x && mouseX <= x + 160 && index >= 0 && index < manager.getModules().size()) {
            manager.getModules().get(index).toggle();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
