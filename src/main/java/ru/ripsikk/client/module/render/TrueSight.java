package ru.ripsikk.client.module.render;

import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class TrueSight extends Module {
    public static TrueSight INSTANCE;
    public TrueSight() {
        super("TrueSight", Category.RENDER);
        INSTANCE = this;
    }
}
