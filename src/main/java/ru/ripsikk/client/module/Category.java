package ru.ripsikk.client.module;

public enum Category {
    VISUALS("Визуалы"),
    HUD("HUD"),
    EFFECTS("Эффекты"),
    WORLD_PVP("Мир и PvP");

    private final String displayName;

    Category(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
