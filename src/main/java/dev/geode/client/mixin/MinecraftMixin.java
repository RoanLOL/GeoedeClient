package dev.geode.client.mixin;

import org.lwjgl.opengl.Display;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.client.Minecraft;
import net.minecraft.client.world.ClientWorld;

import dev.geode.client.perf.RenderCulling;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
	@Shadow
	public ClientWorld world;

	@ModifyReturnValue(method = "getMaxFramerate", at = @At("RETURN"))
	private int geodeclient$limitFramerate(int vanilla) {
		return RenderCulling.maxFramerate(vanilla, this.world != null, Display.isActive());
	}
}
