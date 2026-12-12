package noinvnav.mixin;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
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
        if (key == GLFW.GLFW_KEY_W
                || key == GLFW.GLFW_KEY_A
                || key == GLFW.GLFW_KEY_S
                || key == GLFW.GLFW_KEY_D
                || key == GLFW.GLFW_KEY_SPACE
                || key == GLFW.GLFW_KEY_TAB) {
            cir.setReturnValue(false);
        }
    }
}
