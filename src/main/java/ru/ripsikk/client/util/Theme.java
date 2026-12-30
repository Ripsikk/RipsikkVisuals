package ru.ripsikk.client.util;

public final class Theme {
    public static final int[] PRESETS = {
            0xFFFF2B85, // Малиновый
            0xFF00E5FF, // Голубой
            0xFF00FF88, // Зелёный
            0xFFAA00FF, // Фиолетовый
            0xFFFFB800, // Золотой
            0xFFFF4444, // Красный
            0xFFFFFFFF  // Белый
    };
    public static final String[] NAMES = {
            "Малиновый", "Голубой", "Зелёный", "Фиолетовый", "Золотой", "Красный", "Белый"
    };

    private static int primary = 0xFFFF2B85;
    private static int presetIndex = 0;

    private Theme() {}

    public static int getPrimary() {
        return primary | 0xFF000000;
    }

    public static void setPrimary(int color) {
        primary = color | 0xFF000000;
    }

    public static int getPresetIndex() {
        return presetIndex;
    }

    public static void setPresetIndex(int index) {
        presetIndex = Math.floorMod(index, PRESETS.length);
        primary = PRESETS[presetIndex];
    }

    public static String getPresetName() {
        return NAMES[presetIndex];
    }

    public static int withAlpha(int color, int alpha) {
        return (alpha << 24) | (color & 0x00FFFFFF);
    }

    public static int accentBg() {
        return withAlpha(getPrimary(), 0x33);
    }

    public static int accentBorder() {
        return withAlpha(getPrimary(), 0xFF);
    }
}
