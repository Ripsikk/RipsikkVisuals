package ru.ripsikk.client.util;

public final class Easing {
    private Easing() {}

    public static float easeOutCubic(float t) {
        float f = 1f - t;
        return 1f - f * f * f;
    }

    public static float easeInOutQuad(float t) {
        return t < 0.5f ? 2f * t * t : 1f - (float) Math.pow(-2f * t + 2f, 2) / 2f;
    }

    public static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}
