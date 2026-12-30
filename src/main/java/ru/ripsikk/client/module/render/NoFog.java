package ru.ripsikk.client.module.render;

import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class NoFog extends Module {
    public static NoFog INSTANCE;
    public NoFog() {
        super("NoFog", Category.RENDER);
        INSTANCE = this;
    }
}
