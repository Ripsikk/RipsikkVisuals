package ru.ripsikk.client.mixin;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Element.class)
public interface ElementMixin {

    @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true)
    private void ripsikk$mouseDragged(Click click, double deltaX, double deltaY, CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof ChatScreen)) return;

        if (ChatScreenMixin.dragging != null) {
            ChatScreenMixin.dragging.setPos(
                    (int) (click.x() - ChatScreenMixin.dragOffsetX),
                    (int) (click.y() - ChatScreenMixin.dragOffsetY)
            );
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "mouseReleased", at = @At("HEAD"), cancellable = true)
    private void ripsikk$mouseReleased(Click click, CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof ChatScreen)) return;

        if (ChatScreenMixin.dragging != null) {
            ChatScreenMixin.dragging = null;
            cir.setReturnValue(true);
        }
    }
}
