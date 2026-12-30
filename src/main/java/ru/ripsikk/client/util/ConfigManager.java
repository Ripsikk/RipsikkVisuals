package ru.ripsikk.client.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Module;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path DIR = FabricLoader.getInstance().getConfigDir().resolve("ripsikk");

    private ConfigManager() {}

    public static void save() {
        try {
            Files.createDirectories(DIR);
            JsonObject root = new JsonObject();
            root.addProperty("theme", Theme.getPresetIndex());

            JsonObject hud = new JsonObject();
            for (HudElement e : HudManager.ELEMENTS) {
                JsonObject o = new JsonObject();
                o.addProperty("x", e.getX());
                o.addProperty("y", e.getY());
                hud.add(e.getClass().getSimpleName(), o);
            }
            root.add("hud", hud);

            JsonObject mods = new JsonObject();
            for (Module m : RipsikkClient.MODULE_MANAGER.getModules()) {
                mods.addProperty(m.getName(), m.isEnabled());
            }
            root.add("modules", mods);

            Files.writeString(DIR.resolve("config.json"), GSON.toJson(root));
        } catch (IOException ignored) {}
    }

    public static void load() {
        try {
            Path file = DIR.resolve("config.json");
            if (!Files.exists(file)) return;
            JsonObject root = GSON.fromJson(Files.readString(file), JsonObject.class);
            if (root == null) return;

            if (root.has("theme")) {
                Theme.setPresetIndex(root.get("theme").getAsInt());
            }

            if (root.has("hud")) {
                JsonObject hud = root.getAsJsonObject("hud");
                for (HudElement e : HudManager.ELEMENTS) {
                    String key = e.getClass().getSimpleName();
                    if (hud.has(key)) {
                        JsonObject o = hud.getAsJsonObject(key);
                        e.setPos(o.get("x").getAsInt(), o.get("y").getAsInt());
                    }
                }
            }

            if (root.has("modules")) {
                JsonObject mods = root.getAsJsonObject("modules");
                for (Module m : RipsikkClient.MODULE_MANAGER.getModules()) {
                    if (mods.has(m.getName())) {
                        m.setEnabled(mods.get(m.getName()).getAsBoolean());
                    }
                }
            }
        } catch (Exception ignored) {}
    }
}
