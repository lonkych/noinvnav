package noinvnav.mixin;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerScreen.class)
public abstract class ExampleMixin extends Screen {

    protected ExampleMixin(Component title) {
        super(title);
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void noinvnav$blockWasdSpaceTab(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (this.getFocused() instanceof EditBox editBox && editBox.canConsumeInput()) {
            return;
        }

        int key = event.key();
        // 87 = W, 65 = A, 83 = S, 68 = D, 32 = Space, 258 = Tab
        if (key == 87 || key == 65 || key == 83 || key == 68 || key == 32 || key == 258) {
            cir.setReturnValue(false);
        }
    }
}
