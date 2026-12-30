package ru.ripsikk.client.gui;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.module.ModuleManager;
import ru.ripsikk.client.util.ConfigManager;
import ru.ripsikk.client.util.Theme;

import java.util.List;
import java.util.stream.Collectors;

public class ClickGuiScreen extends Screen {
    private Category selectedCategory = Category.VISUALS;
    private boolean colorMenu = false;

    public ClickGuiScreen() {
        super(Text.literal("Ripsikk Visuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x99000000);

        int leftW = 120;
        context.fill(0, 0, leftW, this.height, 0xEE101016);
        context.fill(leftW - 1, 0, leftW, this.height, Theme.getPrimary());

        context.drawTextWithShadow(this.textRenderer, "Ripsikk", 12, 12, Theme.getPrimary());
        context.drawTextWithShadow(this.textRenderer, "Visuals", 12, 26, 0xFF888899);

        int yCat = 54;
        for (Category cat : Category.values()) {
            if (!cat.isTab()) continue;
            boolean active = cat == selectedCategory;
            if (active) {
                context.fill(4, yCat - 4, leftW - 4, yCat + 16, Theme.accentBg());
            }
            int col = active ? Theme.getPrimary() : 0xFFDDDDEE;
            context.drawTextWithShadow(this.textRenderer, cat.getDisplayName(), 16, yCat, col);
            yCat += 26;
        }

        int cbY = this.height - 36;
        context.fill(10, cbY, 110, cbY + 24, Theme.accentBg());
        context.fill(10, cbY, 13, cbY + 24, Theme.getPrimary());
        context.drawTextWithShadow(this.textRenderer, "■ Цвет", 18, cbY + 8, 0xFFFFFFFF);

        int rx = 140, ry = 20;
        context.drawTextWithShadow(this.textRenderer, selectedCategory.getDisplayName(), rx, ry, 0xFFFFFFFF);
        String preset = Theme.getPresetName();
        context.drawTextWithShadow(this.textRenderer, preset, this.width - this.textRenderer.getWidth(preset) - 20, ry, Theme.getPrimary());

        ModuleManager manager = RipsikkClient.MODULE_MANAGER;
        List<Module> filtered = manager.getModules().stream()
                .filter(m -> m.getCategory().getTab() == selectedCategory)
                .collect(Collectors.toList());

        int rowY = 54;
        for (Module m : filtered) {
            context.fill(rx, rowY, rx + 260, rowY + 34, 0xCC181822);
            context.drawTextWithShadow(this.textRenderer, m.getName(), rx + 10, rowY + 6, 0xFFFFFFFF);
            int swX = rx + 260 - 34;
            context.fill(swX, rowY + 8, swX + 26, rowY + 24, m.isEnabled() ? Theme.getPrimary() : 0xFF333344);
            context.fill(swX + (m.isEnabled() ? 14 : 2), rowY + 10, swX + (m.isEnabled() ? 24 : 12), rowY + 22, 0xFFFFFFFF);
            rowY += 38;
            if (rowY > this.height - 30) break;
        }

        if (colorMenu) {
            int mx = this.width / 2 - 120, my = this.height / 2 - 80;
            context.fill(mx, my, mx + 240, my + 160, 0xEE12121A);
            context.fill(mx, my, mx + 240, my + 2, Theme.getPrimary());
            context.drawTextWithShadow(this.textRenderer, "Выбор цвета", mx + 12, my + 10, 0xFFFFFFFF);
            for (int i = 0; i < Theme.PRESETS.length; i++) {
                int cx = mx + 14 + (i % 4) * 54;
                int cy = my + 36 + (i / 4) * 34;
                context.fill(cx, cy, cx + 44, cy + 24, Theme.PRESETS[i]);
                context.fill(cx, cy, cx + 44, cy + 2, 0xFFFFFFFF);
                context.fill(cx, cy + 22, cx + 44, cy + 24, 0xFF000000);
            }
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x(), my = click.y();

        if (colorMenu) {
            int cx0 = this.width / 2 - 120 + 14;
            int cy0 = this.height / 2 - 80 + 36;
            for (int i = 0; i < Theme.PRESETS.length; i++) {
                int cx = cx0 + (i % 4) * 54;
                int cy = cy0 + (i / 4) * 34;
                if (mx >= cx && mx <= cx + 44 && my >= cy && my <= cy + 24) {
                    Theme.setPresetIndex(i);
                    ConfigManager.save();
                    colorMenu = false;
                    return true;
                }
            }
            colorMenu = false;
            return true;
        }

        if (mx >= 10 && mx <= 110 && my >= this.height - 36 && my <= this.height - 12) {
            colorMenu = true;
            return true;
        }

        int yCat = 54;
        for (Category cat : Category.values()) {
            if (!cat.isTab()) continue;
            if (mx >= 4 && mx <= 116 && my >= yCat - 4 && my <= yCat + 16) {
                selectedCategory = cat;
                return true;
            }
            yCat += 26;
        }

        ModuleManager manager = RipsikkClient.MODULE_MANAGER;
        List<Module> filtered = manager.getModules().stream()
                .filter(m -> m.getCategory().getTab() == selectedCategory)
                .collect(Collectors.toList());

        int rx = 140, rowY = 54;
        for (Module m : filtered) {
            if (mx >= rx && mx <= rx + 260 && my >= rowY && my <= rowY + 34) {
                m.toggle();
                ConfigManager.save();
                return true;
            }
            rowY += 38;
            if (rowY > this.height - 30) break;
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
