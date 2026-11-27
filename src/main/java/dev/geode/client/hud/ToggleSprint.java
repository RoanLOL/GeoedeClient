package dev.geode.client.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.options.GameOptions;
import net.minecraft.client.options.KeyBinding;

import dev.geode.client.config.GeodeConfig;

/**
 * Toggle sprint: each press of the sprint key flips a latch, and while the latch is set the sprint key reads as held.
 * Vanilla then starts and stops sprinting by its own rules, the same as if the key were physically held down.
 */
public final class ToggleSprint {
	private static boolean latched;

	private ToggleSprint() {}

	/** Called for every key and mouse press that reaches the game (not GUI screens). */
	public static void onKeyClick(int keyCode) {
		if (keyCode == 0 || !GeodeConfig.V.toggleSprint) {
			return;
		}
		GameOptions options = options();
		if (options != null && keyCode == options.sprintKey.getKeyCode()) {
			latched = !latched;
		}
	}

	public static boolean isLatchedKey(KeyBinding keyBinding) {
		if (!latched || !GeodeConfig.V.toggleSprint) {
			return false;
		}
		GameOptions options = options();
		return options != null && keyBinding == options.sprintKey;
	}

	public static boolean isLatched() {
		return latched && GeodeConfig.V.toggleSprint;
	}

	private static GameOptions options() {
		Minecraft minecraft = Minecraft.getInstance();
		return minecraft == null ? null : minecraft.options;
	}
}
