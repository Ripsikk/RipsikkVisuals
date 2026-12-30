package ru.ripsikk.client.module;

import ru.ripsikk.client.module.hud.*;
import ru.ripsikk.client.module.misc.AutoSprint;
import ru.ripsikk.client.module.misc.NoHurtCam;
import ru.ripsikk.client.module.misc.Zoom;
import ru.ripsikk.client.module.render.*;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void init() {
        modules.add(new WatermarkHud());
        modules.add(new CoordinatesHud());
        modules.add(new ArrayListHud());
        modules.add(new KeystrokesHud());
        modules.add(new Crosshair());

        modules.add(new TargetESP());
        modules.add(new JumpCircles());
        modules.add(new Tracers());
        modules.add(new BoxESP());
        modules.add(new Trail());
        modules.add(new HitEffect());
        modules.add(new BlockOverlay());
        modules.add(new ChinaHat());

        modules.add(new FullBright());
        modules.add(new NoFog());
        modules.add(new TrueSight());
        modules.add(new Zoom());

        modules.add(new FreeLook());
        modules.add(new DeathEffect());
        modules.add(new AutoSprint());
        modules.add(new NoHurtCam());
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

    public Module getModuleByName(String name) {
        for (Module m : modules) {
            if (m.getName().equalsIgnoreCase(name)) return m;
        }
        return null;
    }
}
