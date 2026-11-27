package dev.geode.client.perf;

import net.minecraft.block.entity.BeaconBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.living.ArmorStandEntity;
import net.minecraft.entity.living.LivingEntity;
import net.minecraft.entity.living.player.PlayerEntity;

import dev.geode.client.config.GeodeConfig;

/** Distance checks for entity and block entity rendering, plus the FPS cap. Runs every frame, so nothing here allocates. */
public final class RenderCulling {
	/** Players closer than this are always rendered, whatever the configured entity distance is. */
	private static final int MIN_PLAYER_DISTANCE = 16;

	private RenderCulling() {}

	public static boolean shouldRenderEntity(Entity entity, double cameraX, double cameraY, double cameraZ) {
		GeodeConfig.Values v = GeodeConfig.V;

		if (v.hideArmorStands && entity instanceof ArmorStandEntity && !entity.hasCustomName()) {
			return false;
		}

		int distance = v.entityRenderDistance;
		if (distance <= 0 || !(entity instanceof LivingEntity)) {
			return true;
		}

		Minecraft minecraft = Minecraft.getInstance();
		if (entity == minecraft.player || entity == minecraft.getCamera()) {
			return true;
		}

		if (entity instanceof PlayerEntity && distance < MIN_PLAYER_DISTANCE) {
			distance = MIN_PLAYER_DISTANCE;
		}

		double dx = entity.x - cameraX;
		double dy = entity.y - cameraY;
		double dz = entity.z - cameraZ;
		return dx * dx + dy * dy + dz * dz <= (double) distance * distance;
	}

	/** Squared view distance to use for a block entity, given the vanilla value. */
	public static double blockEntityViewDistanceSq(BlockEntity blockEntity, double vanillaSq) {
		int distance = GeodeConfig.V.tileEntityRenderDistance;
		// Beacon beams are meant to be seen from far away, so they keep the vanilla distance.
		if (distance <= 0 || blockEntity instanceof BeaconBlockEntity) {
			return vanillaSq;
		}

		double limitSq = (double) distance * distance;
		return vanillaSq < limitSq ? vanillaSq : limitSq;
	}

	/** FPS cap for the current game state, given the vanilla cap. */
	public static int maxFramerate(int vanilla, boolean worldLoaded, boolean windowActive) {
		GeodeConfig.Values v = GeodeConfig.V;
		int fps = vanilla;

		if (!worldLoaded && v.menuFps > 0) {
			fps = v.menuFps;
		}

		if (!windowActive && v.unfocusedFps > 0 && fps > v.unfocusedFps) {
			fps = v.unfocusedFps;
		}

		return fps;
	}
}
