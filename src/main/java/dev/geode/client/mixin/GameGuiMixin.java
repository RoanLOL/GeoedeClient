package dev.geode.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.gui.GameGui;

import dev.geode.client.hud.GeodeHud;

@Mixin(GameGui.class)
public abstract class GameGuiMixin {
	@Inject(method = "render(F)V", at = @At("TAIL"))
	private void geodeclient$renderHud(float tickDelta, CallbackInfo ci) {
		GeodeHud.render();
	}
}
