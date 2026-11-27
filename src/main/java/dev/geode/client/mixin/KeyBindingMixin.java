package dev.geode.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.client.options.KeyBinding;

import dev.geode.client.hud.CpsTracker;
import dev.geode.client.hud.ToggleSprint;

@Mixin(KeyBinding.class)
public abstract class KeyBindingMixin {
	/** Mouse buttons reach {@code KeyBinding.click} as {@code button - 100}, and only while no GUI screen takes input. */
	@Unique
	private static final int GEODECLIENT$LEFT_MOUSE = -100;
	@Unique
	private static final int GEODECLIENT$RIGHT_MOUSE = -99;

	@Inject(method = "click", at = @At("HEAD"))
	private static void geodeclient$onClick(int keyCode, CallbackInfo ci) {
		if (keyCode == GEODECLIENT$LEFT_MOUSE) {
			CpsTracker.LEFT.click();
		} else if (keyCode == GEODECLIENT$RIGHT_MOUSE) {
			CpsTracker.RIGHT.click();
		}
		ToggleSprint.onKeyClick(keyCode);
	}

	@ModifyReturnValue(method = "isPressed", at = @At("RETURN"))
	private boolean geodeclient$latchSprint(boolean pressed) {
		return pressed || ToggleSprint.isLatchedKey((KeyBinding) (Object) this);
	}
}
