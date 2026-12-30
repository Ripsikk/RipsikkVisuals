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
            for (Module m : RipsikkClient.MODULE_MANAGER.getModules()) {
                JsonObject obj = new JsonObject();
                obj.addProperty("enabled", m.isEnabled());
                root.add(m.getName(), obj);
            }
            Files.writeString(DIR.resolve("config.json"), GSON.toJson(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void load() {
        try {
            Path file = DIR.resolve("config.json");
            if (!Files.exists(file)) return;
            JsonObject root = GSON.fromJson(Files.readString(file), JsonObject.class);
            if (root == null) return;
            for (Module m : RipsikkClient.MODULE_MANAGER.getModules()) {
                if (root.has(m.getName())) {
                    JsonObject obj = root.getAsJsonObject(m.getName());
                    if (obj.has("enabled")) {
                        m.setEnabled(obj.get("enabled").getAsBoolean());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
