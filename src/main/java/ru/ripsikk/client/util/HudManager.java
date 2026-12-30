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

    private HudManager() {}

    public static void init() {
        ELEMENTS.clear();
        FPS = new FpsHud(180, 8);
        POTIONS = new PotionHud(8, 80);
        TARGET = new TargetHud(160, 130);
        SELF = new SelfHud(8, 180);
        ELEMENTS.add(FPS);
        ELEMENTS.add(POTIONS);
        ELEMENTS.add(TARGET);
        ELEMENTS.add(SELF);
    }

    public static HudElement getHovered(double mouseX, double mouseY) {
        for (int i = ELEMENTS.size() - 1; i >= 0; i--) {
            HudElement e = ELEMENTS.get(i);
            if (e.isVisible() && e.isHovered(mouseX, mouseY)) return e;
        }
        return null;
    }
}
