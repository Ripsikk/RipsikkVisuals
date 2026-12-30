package ru.ripsikk.client.module;

import ru.ripsikk.client.module.hud.CoordinatesHud;
import ru.ripsikk.client.module.hud.WatermarkHud;
import ru.ripsikk.client.module.render.NoFog;
import ru.ripsikk.client.module.render.TargetESP;
import ru.ripsikk.client.module.render.TrueSight;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void init() {
        modules.add(new WatermarkHud());
        modules.add(new CoordinatesHud());
        modules.add(new NoFog());
        modules.add(new TrueSight());
        modules.add(new TargetESP());
    }

    public void onTick() {
        for (Module m : modules) {
            if (m.isEnabled()) m.onTick();
        }
    }

    public List<Module> getModules() { return modules; }

    public <T extends Module> T getModule(Class<T> clazz) {
        for (Module m : modules) {
            if (clazz.isInstance(m)) return clazz.cast(m);
        }
        return null;
    }
}
