package dev.geode.client.hud;

/**
 * Caches of the HUD's number strings. Each string is built the first time its value is shown and reused after that,
 * so drawing the HUD each frame does not allocate.
 */
final class HudText {
	private static final int MAX_FPS = 2000;
	private static final int MAX_CPS = 64;

	private static final String[] FPS = new String[MAX_FPS + 1];
	private static final String[][] CPS_LINE = new String[MAX_CPS + 1][];
	private static final String[] CPS_KEY = new String[MAX_CPS + 1];

	private HudText() {}

	/** "FPS: 144" */
	static String fps(int fps) {
		int i = clamp(fps, MAX_FPS);
		String s = FPS[i];
		if (s == null) {
			s = FPS[i] = "FPS: " + i + (i == MAX_FPS ? "+" : "");
		}
		return s;
	}

	/** "CPS: 12 | 4" */
	static String cpsLine(int left, int right) {
		int l = clamp(left, MAX_CPS);
		int r = clamp(right, MAX_CPS);
		String[] row = CPS_LINE[l];
		if (row == null) {
			row = CPS_LINE[l] = new String[MAX_CPS + 1];
		}
		String s = row[r];
		if (s == null) {
			s = row[r] = "CPS: " + l + " | " + r;
		}
		return s;
	}

	/** "12 CPS" for the mouse keys in the keystrokes display. */
	static String cpsKey(int cps) {
		int i = clamp(cps, MAX_CPS);
		String s = CPS_KEY[i];
		if (s == null) {
			s = CPS_KEY[i] = i + " CPS";
		}
		return s;
	}

	private static int clamp(int value, int max) {
		return value < 0 ? 0 : (value > max ? max : value);
	}
}
