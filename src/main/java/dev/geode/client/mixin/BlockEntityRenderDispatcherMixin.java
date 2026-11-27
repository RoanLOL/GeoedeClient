package dev.geode.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;

import dev.geode.client.perf.RenderCulling;

@Mixin(BlockEntityRenderDispatcher.class)
public abstract class BlockEntityRenderDispatcherMixin {
	@ModifyExpressionValue(
		method = "render(Lnet/minecraft/block/entity/BlockEntity;FI)V",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/block/entity/BlockEntity;getSquaredViewDistance()D")
	)
	private double geodeclient$limitViewDistance(double original, @Local(argsOnly = true) BlockEntity blockEntity) {
		return RenderCulling.blockEntityViewDistanceSq(blockEntity, original);
	}
}
