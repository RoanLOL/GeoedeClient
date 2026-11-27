package dev.geode.client.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.client.ParticleManager;
import net.minecraft.client.entity.particle.Particle;

import dev.geode.client.config.GeodeConfig;

/**
 * Caps the total particle count. Once the cap is reached, new particles are dropped and old ones are kept,
 * so the vanilla evict-the-oldest step is skipped as well.
 */
@Mixin(ParticleManager.class)
public abstract class ParticleManagerMixin {
	@Shadow
	private List<Particle>[][] particles;

	@Unique
	private boolean geodeclient$dropNext;

	@ModifyExpressionValue(method = "add", at = @At(value = "INVOKE", target = "Ljava/util/List;size()I"))
	private int geodeclient$checkCap(int layerSize) {
		int cap = GeodeConfig.V.maxParticles;
		if (cap > 0) {
			int total = 0;
			List<Particle>[][] layers = this.particles;
			for (int i = 0; i < layers.length; i++) {
				List<Particle>[] layer = layers[i];
				for (int j = 0; j < layer.length; j++) {
					total += layer[j].size();
				}
			}
			if (total >= cap) {
				this.geodeclient$dropNext = true;
				return 0; // keeps vanilla from evicting an old particle
			}
		}
		this.geodeclient$dropNext = false;
		return layerSize;
	}

	@SuppressWarnings({"rawtypes", "unchecked"})
	@Redirect(method = "add", at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z"))
	private boolean geodeclient$addUnlessCapped(List list, Object particle) {
		if (this.geodeclient$dropNext) {
			this.geodeclient$dropNext = false;
			return false;
		}
		return list.add(particle);
	}
}
