package noinvnav.mixin;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public abstract class ExampleMixin {

    @Shadow
    @Nullable
    public abstract GuiEventListener getFocused();

    @Unique
    private boolean noinvnav$shouldBlockKey(int key) {
        // Срабатываем только в инвентаре, сундуках, верстаке и т.д.
        if (!((Object) this instanceof AbstractContainerScreen<?>)) {
            return false;
        }
        // Не блокируем ввод текста в поиске креатива или наковальне
        if (this.getFocused() instanceof EditBox editBox && editBox.canConsumeInput()) {
            return false;
        }
        // 87=W, 65=A, 83=S, 68=D, 32=Space, 258=Tab
        // 262=Right, 263=Left, 264=Down, 265=Up (на всякий случай)
        return key == 87 || key == 65 || key == 83 || key == 68
                || key == 32 || key == 258
                || key == 262 || key == 263 || key == 264 || key == 265;
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void noinvnav$onKeyPressed(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (noinvnav$shouldBlockKey(event.key())) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "keyReleased", at = @At("HEAD"), cancellable = true)
    private void noinvnav$onKeyReleased(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (noinvnav$shouldBlockKey(event.key())) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "charTyped", at = @At("HEAD"), cancellable = true)
    private void noinvnav$onCharTyped(CharacterEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof AbstractContainerScreen<?>)) {
            return;
        }
        if (this.getFocused() instanceof EditBox editBox && editBox.canConsumeInput()) {
            return;
        }
        int cp = event.codepoint();
        // Блокируем символы w/W, a/A, s/S, d/D, пробел и табуляцию
        if (cp == 'w' || cp == 'W' || cp == 'a' || cp == 'A'
                || cp == 's' || cp == 'S' || cp == 'd' || cp == 'D'
                || cp == ' ' || cp == '\t') {
            cir.setReturnValue(false);
        }
    }
}
