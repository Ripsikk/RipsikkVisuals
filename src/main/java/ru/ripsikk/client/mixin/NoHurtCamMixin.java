package ru.ripsikk.client.mixin;

import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.ripsikk.client.RipsikkClient;
import ru.ripsikk.client.module.Module;

@Mixin(GameRenderer.class)
public class NoHurtCamMixin {
    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
    private void ripsikk$noHurtCam(net.minecraft.client.util.math.MatrixStack matrices, float delta, CallbackInfo ci) {
        Module m = RipsikkClient.MODULE_MANAGER.getModuleByName("NoHurtCam");
        if (m != null && m.isEnabled()) ci.cancel();
    }
}
