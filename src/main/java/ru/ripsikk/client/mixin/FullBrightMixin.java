package ru.ripsikk.client.mixin;

import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Module;

@Mixin(LightmapTextureManager.class)
public class FullBrightMixin {
    @Inject(method = "getBrightness", at = @At("HEAD"), cancellable = true)
    private static void ripsikk$fullBright(CallbackInfoReturnable<Float> cir) {
        Module m = RipsikkClient.MODULE_MANAGER.getModuleByName("FullBright");
        if (m != null && m.isEnabled()) cir.setReturnValue(1.0f);
    }
}
