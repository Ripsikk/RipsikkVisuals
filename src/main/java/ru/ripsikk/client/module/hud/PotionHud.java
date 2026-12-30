package ru.ripsikk.client.module.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.Theme;

import java.util.Collection;

public class PotionHud extends HudElement {
    public PotionHud(int x, int y) {
        super(x, y, 140, 24);
    }

    @Override
    public void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (tickCounter == null) {
            width = 120;
            height = 22;
            context.fill(x, y, x + width, y + height, 0xCC121218);
            context.fill(x, y, x + 3, y + height, Theme.getPrimary());
            context.drawTextWithShadow(mc.textRenderer, "Potions", x + 8, y + 6, 0xFFFFFFFF);
            return;
        }
        if (mc.player == null) return;
        Collection<StatusEffectInstance> effects = mc.player.getStatusEffects();
        if (effects.isEmpty()) {
            width = 0;
            height = 0;
            return;
        }

        int rowH = 22;
        int maxW = 120;
        int curY = y;
        for (StatusEffectInstance inst : effects) {
            StatusEffect eff = inst.getEffectType().value();
            Identifier id = Registries.STATUS_EFFECT.getId(eff);
            if (id == null) continue;

            String name = eff.getName().getString();
            int sec = inst.getDuration() / 20;
            String time = inst.isInfinite() ? "∞" : String.format("%d:%02d", sec / 60, sec % 60);
            int amp = inst.getAmplifier();
            String lvl = amp > 0 ? " " + toRoman(amp + 1) : "";

            int w = Math.max(110, mc.textRenderer.getWidth(name + lvl + " " + time) + 34);
            maxW = Math.max(maxW, w);

            context.fill(x, curY, x + w, curY + rowH - 2, 0xCC121218);
            context.fill(x, curY, x + 3, curY + rowH - 2, Theme.getPrimary());

            Identifier tex = Identifier.of(id.getNamespace(), "textures/mob_effect/" + id.getPath() + ".png");
            context.drawTexture(RenderPipelines.GUI_TEXTURED, tex, x + 6, curY + 2, 0, 0, 16, 16, 16, 16);
            context.drawTextWithShadow(mc.textRenderer, name + lvl, x + 26, curY + 3, 0xFFFFFFFF);
            context.drawTextWithShadow(mc.textRenderer, time, x + w - mc.textRenderer.getWidth(time) - 5, curY + 3, Theme.getPrimary());
            curY += rowH;
        }
        width = maxW;
        height = curY - y;
    }

    private static String toRoman(int n) {
        return switch (n) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            default -> String.valueOf(n);
        };
    }
}
