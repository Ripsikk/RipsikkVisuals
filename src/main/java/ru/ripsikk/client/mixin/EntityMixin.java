package ru.ripsikk.client.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.ripsikk.client.module.render.FreeLook;

@Mixin(Entity.class)
public class EntityMixin {

    @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
    private void ripsikk$freeLook(double cursorDeltaX, double cursorDeltaY, CallbackInfo ci) {
        if (!((Object) this instanceof ClientPlayerEntity)) return;

        if (FreeLook.isActive()) {
            FreeLook.yaw += (float) (cursorDeltaX * 0.15);
            FreeLook.pitch += (float) (cursorDeltaY * 0.15);
            FreeLook.pitch = MathHelper.clamp(FreeLook.pitch, -90f, 90f);
            ci.cancel();
        }
    }
}
