package ru.ripsikk.client.util;

import java.awt.Color;

public final class ColorUtil {
    private ColorUtil() {}

    public static int gradient(int c1, int c2, float t) {
        int r1 = (c1 >> 16) & 0xFF, g1 = (c1 >> 8) & 0xFF, b1 = c1 & 0xFF, a1 = (c1 >> 24) & 0xFF;
        int r2 = (c2 >> 16) & 0xFF, g2 = (c2 >> 8) & 0xFF, b2 = c2 & 0xFF, a2 = (c2 >> 24) & 0xFF;
        int r = (int) (r1 + (r2 - r1) * t);
        int g = (int) (g1 + (g2 - g1) * t);
        int b = (int) (b1 + (b2 - b1) * t);
        int a = (int) (a1 + (a2 - a1) * t);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public static int rainbow(int speed, int offset) {
        long time = System.currentTimeMillis();
        float hue = ((time + offset * 100L) % (long) speed) / (float) speed;
        return Color.HSBtoRGB(hue, 0.75f, 1f);
    }

    public static int alpha(int color, int alpha) {
        return (alpha << 24) | (color & 0x00FFFFFF);
    }
}
