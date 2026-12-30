package ru.ripsikk.client.mixin;

import net.minecraft.client.render.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.ripsikk.client.module.render.NoFog;

@Mixin(FogRenderer.class)
public class NoFogMixin {
    @Inject(method = "toggleFog", at = @At("HEAD"), cancellable = true)
    private static void ripsikk$noFog(CallbackInfoReturnable<Boolean> cir) {
        if (NoFog.INSTANCE != null && NoFog.INSTANCE.isEnabled()) {
            cir.setReturnValue(false);
        }
    }
}
