package ru.ripsikk.client.mixin;

import net.minecraft.client.render.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.ripsikk.client.module.render.NoFog;

@Mixin(FogRenderer.class)
public class NoFogMixin {
    @Inject(method = "applyFog", at = @At("HEAD"), cancellable = true)
    private static void ripsikk$noFog(CallbackInfo ci) {
        if (NoFog.INSTANCE != null && NoFog.INSTANCE.isEnabled()) {
            ci.cancel();
        }
    }
}
