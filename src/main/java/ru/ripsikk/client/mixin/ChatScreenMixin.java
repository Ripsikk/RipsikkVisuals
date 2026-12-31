package ru.ripsikk.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.ripsikk.client.util.HudElement;
import ru.ripsikk.client.util.HudManager;

@Mixin(Screen.class)
public class ChatScreenMixin {

    private static HudElement dragging;
    private static int dragOffsetX, dragOffsetY;

    @Inject(method = "render", at = @At("TAIL"))
    private void ripsikk$renderHud(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (!(this instanceof ChatScreen)) return;

        for (HudElement el : HudManager.ELEMENTS) {
            if (!el.isVisible()) continue;

            el.render(context, null);

            int ex = el.getX(), ey = el.getY(), ew = el.getWidth(), eh = el.getHeight();
            if (ew > 0 && eh > 0) {
                context.fill(ex - 1, ey - 1, ex + ew + 1, ey + 1, 0xFFFF2B85);
                context.fill(ex - 1, ey + eh, ex + ew + 1, ey + eh + 1, 0xFFFF2B85);
                context.fill(ex - 1, ey - 1, ex, ey + eh + 1, 0xFFFF2B85);
                context.fill(ex + ew, ey - 1, ex + ew + 1, ey + eh + 1, 0xFFFF2B85);
            }
        }
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void ripsikk$mouseClicked(double mouseX, double mouseY, int button, CallbackInfo ci) {
        if (!(this instanceof ChatScreen)) return;
        if (button != 0) return;

        HudElement hovered = HudManager.getHovered(mouseX, mouseY);
        if (hovered != null) {
            dragging = hovered;
            dragOffsetX = (int) (mouseX - hovered.getX());
            dragOffsetY = (int) (mouseY - hovered.getY());
            ci.cancel();
        }
    }

    @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true)
    private void ripsikk$mouseDragged(double mouseX, double mouseY, int button,
                                       double deltaX, double deltaY, CallbackInfo ci) {
        if (!(this instanceof ChatScreen)) return;

        if (dragging != null) {
            dragging.setPos((int) (mouseX - dragOffsetX), (int) (mouseY - dragOffsetY));
            ci.cancel();
        }
    }

    @Inject(method = "mouseReleased", at = @At("HEAD"), cancellable = true)
    private void ripsikk$mouseReleased(double mouseX, double mouseY, int button, CallbackInfo ci) {
        if (!(this instanceof ChatScreen)) return;

        if (dragging != null) {
            dragging = null;
            ci.cancel();
        }
    }
}
