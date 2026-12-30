package ru.ripsikk.client.mixin;

import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.ripsikk.client.module.render.FreeLook;

@Mixin(Camera.class)
public class FreeLookCameraMixin {
    @Inject(method = "setRotation", at = @At("HEAD"), cancellable = true)
    private void ripsikk$freeLook(float yaw, float pitch, CallbackInfo ci) {
        if (FreeLook.isActive()) {
            ((Camera)(Object)this).setRotation(FreeLook.yaw, FreeLook.pitch);
            ci.cancel();
        }
    }
}
