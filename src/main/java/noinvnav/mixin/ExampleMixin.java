package noinvnav.mixin;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public class ExampleMixin {

    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "keyPress", at = @At("HEAD"), cancellable = true)
    private void noinvnav$onKeyPress(long window, int action, KeyEvent event, CallbackInfo ci) {
        // Работаем только когда открыт инвентарь, сундук, верстак и т.д.
        if (!(this.minecraft.screen instanceof AbstractContainerScreen<?> screen)) {
            return;
        }

        // Если печатаем в поиске креатива, JEI или наковальне — ничего не блокируем
        if (screen.getFocused() instanceof EditBox editBox && editBox.canConsumeInput()) {
            return;
        }

        int key = event.key();
        // 87=W, 65=A, 83=S, 68=D, 32=Space, 258=Tab
        // 262=Right, 263=Left, 264=Down, 265=Up
        if (key == 87 || key == 65 || key == 83 || key == 68
                || key == 32 || key == 258
                || key == 262 || key == 263 || key == 264 || key == 265) {
            ci.cancel();
        }
    }
}
