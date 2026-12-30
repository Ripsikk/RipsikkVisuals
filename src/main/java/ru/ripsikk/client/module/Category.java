package ru.ripsikk.client.module;

public enum Category {
    VISUALS("Визуалы"),
    HUD("HUD"),
    EFFECTS("Эффекты"),
    WORLD_PVP("Мир и PvP"),
    RENDER("Визуалы"),
    MISC("Мир и PvP");

    private final String displayName;

    Category(String displayName) { this.displayName = displayName; }

    public String getDisplayName() { return displayName; }

    public Category getTab() {
        return switch (this) {
            case RENDER -> VISUALS;
            case MISC -> WORLD_PVP;
            default -> this;
        };
    }

    public boolean isTab() {
        return this == VISUALS || this == HUD || this == EFFECTS || this == WORLD_PVP;
    }
}
