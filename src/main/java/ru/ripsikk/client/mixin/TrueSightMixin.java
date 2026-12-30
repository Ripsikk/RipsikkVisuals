package ru.ripsikk.client.mixin;

import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.ripsikk.client.module.render.TrueSight;

@Mixin(EntityRenderer.class)
public class TrueSightMixin {

    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void ripsikk$trueSight(Entity entity, Frustum frustum,
                                   double x, double y, double z,
                                   CallbackInfoReturnable<Boolean> cir) {
        if (TrueSight.INSTANCE != null && TrueSight.INSTANCE.isEnabled()) {
            cir.setReturnValue(true);
        }
    }
}
