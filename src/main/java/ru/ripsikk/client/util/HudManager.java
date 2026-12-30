package ru.ripsikk.client.util;

import ru.ripsikk.client.module.hud.*;

import java.util.ArrayList;
import java.util.List;

public final class HudManager {
    public static final List<HudElement> ELEMENTS = new ArrayList<>();
    public static FpsHud FPS;
    public static PotionHud POTIONS;
    public static TargetHud TARGET;
    public static SelfHud SELF;
    public static ArmorHud ARMOR;
    public static CooldownsHud COOLDOWNS;
    public static SaturationHud SATURATION;
    public static StreamerModeHud STREAMER;

    private HudManager() {}

    public static void init() {
        ELEMENTS.clear();
        FPS = new FpsHud(180, 8);
        POTIONS = new PotionHud(8, 80);
        TARGET = new TargetHud(160, 130);
        SELF = new SelfHud(8, 180);
        ARMOR = new ArmorHud(8, 220);
        COOLDOWNS = new CooldownsHud(8, 310);
        SATURATION = new SaturationHud(8, 405);
        STREAMER = new StreamerModeHud(8, 430);
        ELEMENTS.add(FPS);
        ELEMENTS.add(POTIONS);
        ELEMENTS.add(TARGET);
        ELEMENTS.add(SELF);
        ELEMENTS.add(ARMOR);
        ELEMENTS.add(COOLDOWNS);
        ELEMENTS.add(SATURATION);
        ELEMENTS.add(STREAMER);
    }

    public static HudElement getHovered(double mouseX, double mouseY) {
        for (int i = ELEMENTS.size() - 1; i >= 0; i--) {
            HudElement e = ELEMENTS.get(i);
            if (e.isVisible() && e.isHovered(mouseX, mouseY)) return e;
        }
        return null;
    }
}
