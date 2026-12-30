package ru.ripsikk.client.mixin;

import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.ripsikk.client.module.render.FreeLook;

@Mixin(Camera.class)
public abstract class FreeLookCameraMixin {
    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Inject(method = "update", at = @At("RETURN"))
    private void ripsikk$freeLook(CallbackInfo ci) {
        if (FreeLook.isActive()) {
            this.setRotation(FreeLook.yaw, FreeLook.pitch);
        }
    }
}
