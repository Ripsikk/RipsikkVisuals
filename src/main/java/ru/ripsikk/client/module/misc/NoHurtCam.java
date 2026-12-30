package ru.ripsikk.client.module.misc;

import ru.ripsikk.client.module.Category;
import ru.ripsikk.client.module.Module;

public class NoHurtCam extends Module {
    public NoHurtCam() {
        super("NoHurtCam", Category.MISC);
        setEnabled(true);
    }
}
