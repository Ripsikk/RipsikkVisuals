package ru.ripsikk.client.gui;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Module;
import ru.ripsikk.client.module.ModuleManager;
import ru.ripsikk.client.util.ConfigManager;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.HudManager;
import ru.ripsikk.client.util.Theme;

public class ClickGuiScreen extends Screen {
    private HudElement dragging;
    private int dragOffsetX, dragOffsetY;
    private boolean colorMenu = false;

    public ClickGuiScreen() {
        super(Text.literal("Ripsikk Visuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x99000000);

        int leftW = 110;
        context.fill(0, 0, leftW, this.height, 0xEE101016);
        context.fill(leftW - 1, 0, leftW, this.height, Theme.getPrimary());

        context.drawTextWithShadow(this.textRenderer, "Ripsikk", 12, 12, Theme.getPrimary());
        context.drawTextWithShadow(this.textRenderer, "Visuals", 12, 26, 0xFF888899);

        int yCat = 54;
        String[] cats = {"Визуалы", "HUD", "Эффекты", "Мир и PvP"};
        for (String c : cats) {
            context.drawTextWithShadow(this.textRenderer, c, 16, yCat, 0xFFDDDDEE);
            yCat += 26;
        }

        int cbY = this.height - 36;
        context.fill(10, cbY, 100, cbY + 24, Theme.accentBg());
        context.fill(10, cbY, 13, cbY + 24, Theme.getPrimary());
        context.drawTextWithShadow(this.textRenderer, "■ Цвет", 18, cbY + 8, 0xFFFFFFFF);

        int rx = 130, ry = 20;
        context.drawTextWithShadow(this.textRenderer, "Визуалы", rx, ry, 0xFFFFFFFF);
        String preset = Theme.getPresetName();
        context.drawTextWithShadow(this.textRenderer, preset, this.width - this.textRenderer.getWidth(preset) - 20, ry, Theme.getPrimary());

        ModuleManager manager = RipsikkClient.MODULE_MANAGER;
        int rowY = 54;
        for (Module m : manager.getModules()) {
            context.fill(rx, rowY, rx + 240, rowY + 34, 0xCC181822);
            context.drawTextWithShadow(this.textRenderer, m.getName(), rx + 10, rowY + 6, 0xFFFFFFFF);
            int swX = rx + 240 - 34;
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

        for (HudElement el : HudManager.ELEMENTS) {
            if (!el.isVisible()) continue;
            el.render(context, null);
            int ex = el.getX(), ey = el.getY(), ew = el.getWidth(), eh = el.getHeight();
            if (ew > 0 && eh > 0) {
                context.fill(ex - 1, ey - 1, ex + ew + 1, ey + 1, Theme.getPrimary());
                context.fill(ex - 1, ey + eh, ex + ew + 1, ey + eh + 1, Theme.getPrimary());
                context.fill(ex - 1, ey - 1, ex, ey + eh + 1, Theme.getPrimary());
                context.fill(ex + ew, ey - 1, ex + ew + 1, ey + eh + 1, Theme.getPrimary());
                context.drawTextWithShadow(this.textRenderer, "Перетащи", ex + 4, ey - 10, Theme.getPrimary());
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

        if (mx >= 10 && mx <= 100 && my >= this.height - 36 && my <= this.height - 12) {
            colorMenu = true;
            return true;
        }

        HudElement hovered = HudManager.getHovered(mx, my);
        if (hovered != null) {
            dragging = hovered;
            dragOffsetX = (int) (mx - hovered.getX());
            dragOffsetY = (int) (my - hovered.getY());
            return true;
        }

        ModuleManager manager = RipsikkClient.MODULE_MANAGER;
        int rx = 130, rowY = 54;
        for (Module m : manager.getModules()) {
            if (mx >= rx && mx <= rx + 240 && my >= rowY && my <= rowY + 34) {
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
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (dragging != null) {
            dragging.setPos((int) (click.x() - dragOffsetX), (int) (click.y() - dragOffsetY));
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        if (dragging != null) {
            dragging = null;
            ConfigManager.save();
            return true;
        }
        return super.mouseReleased(click);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
