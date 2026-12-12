package noinvnav.mixin;

import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public class ExampleMixin {

    @Inject(method = "nextFocusPath", at = @At("HEAD"), cancellable = true)
    private void noinvnav$disableFocusNavigation(FocusNavigationEvent event, CallbackInfoReturnable<ComponentPath> cir) {
        if ((Object) this instanceof AbstractContainerScreen<?>) {
            cir.setReturnValue(null);
        }
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void noinvnav$blockWasdSpaceTab(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof AbstractContainerScreen<?> screen)) {
            return;
        }
        if (screen.getFocused() instanceof EditBox editBox && editBox.canConsumeInput()) {
            return;
        }

        int key = event.key();
        // 87=W, 65=A, 83=S, 68=D, 32=Space, 258=Tab
        // 262=Right, 263=Left, 264=Down, 265=Up
        if (key == 87 || key == 65 || key == 83 || key == 68
                || key == 32 || key == 258
                || key == 262 || key == 263 || key == 264 || key == 265) {
            cir.setReturnValue(false);
        }
    }
}
