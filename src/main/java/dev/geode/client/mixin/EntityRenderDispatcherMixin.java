package dev.geode.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;

import dev.geode.client.perf.RenderCulling;

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
	@ModifyReturnValue(method = "shouldRender", at = @At("RETURN"))
	private boolean geodeclient$cullByDistance(boolean original,
			@Local(argsOnly = true) Entity entity,
			@Local(argsOnly = true, ordinal = 0) double cameraX,
			@Local(argsOnly = true, ordinal = 1) double cameraY,
			@Local(argsOnly = true, ordinal = 2) double cameraZ) {
		return original && RenderCulling.shouldRenderEntity(entity, cameraX, cameraY, cameraZ);
	}
}
