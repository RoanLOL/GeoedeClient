package dev.geode.client.hud;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.Minecraft;
import net.minecraft.client.options.GameOptions;
import net.minecraft.client.render.TextRenderer;
import net.minecraft.client.render.platform.GlStateManager;
import net.minecraft.client.render.vertex.BufferBuilder;
import net.minecraft.client.render.vertex.DefaultVertexFormat;
import net.minecraft.client.render.vertex.Tesselator;

import dev.geode.client.config.GeodeConfig;

/**
 * FPS/CPS text and the keystrokes display. All key backgrounds go out in one tesselator draw, then the labels are
 * drawn with the vanilla font renderer. Strings come from {@link HudText}, so a frame does not allocate.
 */
public final class GeodeHud {
	private static final int KEY = 22;
	private static final int GAP = 2;
	private static final int STEP = KEY + GAP;
	private static final int WIDTH = 3 * KEY + 2 * GAP;
	private static final int MOUSE_KEY = (WIDTH - GAP) / 2;
	private static final int SPACE_HEIGHT = 12;
	private static final int LINE = 10;

	private static final int TEXT = 0xFFFFFFFF;
	private static final int TEXT_PRESSED = 0xFF000000;
	private static final int SPRINT_TEXT = 0xFFFFFF55;

	private static final String SPRINT_LATCHED = "[Sprinting (Toggled)]";

	private GeodeHud() {}

	public static void render() {
		GeodeConfig.Values v = GeodeConfig.V;
		boolean sprintText = ToggleSprint.isLatched();
		if (!v.showFps && !v.showCps && !v.showKeystrokes && !sprintText) {
			return;
		}

		Minecraft minecraft = Minecraft.getInstance();
		GameOptions options = minecraft.options;
		if (options.hideGui || options.debugEnabled) {
			return;
		}

		TextRenderer text = minecraft.textRenderer;

		int y = v.hudY;
		if (v.showFps) {
			text.drawWithShadow(HudText.fps(Minecraft.getCurrentFps()), v.hudX, y, TEXT);
			y += LINE;
		}
		if (v.showCps) {
			text.drawWithShadow(HudText.cpsLine(CpsTracker.LEFT.cps(), CpsTracker.RIGHT.cps()), v.hudX, y, TEXT);
			y += LINE;
		}
		if (sprintText) {
			text.drawWithShadow(SPRINT_LATCHED, v.hudX, y, SPRINT_TEXT);
		}

		if (v.showKeystrokes) {
			renderKeystrokes(text, options, v.keystrokesX, v.keystrokesY);
		}
	}

	private static void renderKeystrokes(TextRenderer text, GameOptions options, int x, int y) {
		boolean w = options.forwardKey.isPressed();
		boolean a = options.leftKey.isPressed();
		boolean s = options.backKey.isPressed();
		boolean d = options.rightKey.isPressed();
		boolean lmb = options.attackKey.isPressed();
		boolean rmb = options.useKey.isPressed();
		boolean space = options.jumpKey.isPressed();

		int row1 = y + STEP;
		int row2 = row1 + STEP;
		int row3 = row2 + STEP;
		int rmbX = x + MOUSE_KEY + GAP;

		// Backgrounds, in one batch.
		Tesselator tesselator = Tesselator.getInstance();
		BufferBuilder buffer = tesselator.getBuffer();
		GlStateManager.enableBlend();
		GlStateManager.disableTexture();
		GlStateManager.blendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO);
		buffer.begin(GL11.GL_QUADS, DefaultVertexFormat.POSITION_COLOR);
		keyQuad(buffer, x + STEP, y, KEY, KEY, w);
		keyQuad(buffer, x, row1, KEY, KEY, a);
		keyQuad(buffer, x + STEP, row1, KEY, KEY, s);
		keyQuad(buffer, x + 2 * STEP, row1, KEY, KEY, d);
		keyQuad(buffer, x, row2, MOUSE_KEY, KEY, lmb);
		keyQuad(buffer, rmbX, row2, MOUSE_KEY, KEY, rmb);
		keyQuad(buffer, x, row3, WIDTH, SPACE_HEIGHT, space);
		// The space bar gets a short line instead of a label.
		int lineShade = space ? 0 : 255;
		quad(buffer, x + WIDTH / 2 - 15, row3 + SPACE_HEIGHT / 2, 30, 1, lineShade, lineShade, lineShade, 255);
		tesselator.end();
		GlStateManager.enableTexture();
		GlStateManager.disableBlend();

		// Labels.
		label(text, "W", x + STEP, y, KEY, KEY, w);
		label(text, "A", x, row1, KEY, KEY, a);
		label(text, "S", x + STEP, row1, KEY, KEY, s);
		label(text, "D", x + 2 * STEP, row1, KEY, KEY, d);
		mouseLabel(text, "LMB", HudText.cpsKey(CpsTracker.LEFT.cps()), x, row2, lmb);
		mouseLabel(text, "RMB", HudText.cpsKey(CpsTracker.RIGHT.cps()), rmbX, row2, rmb);
	}

	private static void keyQuad(BufferBuilder buffer, int x, int y, int width, int height, boolean pressed) {
		if (pressed) {
			quad(buffer, x, y, width, height, 255, 255, 255, 150);
		} else {
			quad(buffer, x, y, width, height, 0, 0, 0, 110);
		}
	}

	private static void quad(BufferBuilder buffer, int x, int y, int width, int height, int r, int g, int b, int alpha) {
		int x2 = x + width;
		int y2 = y + height;
		buffer.vertex(x, y2, 0.0).color(r, g, b, alpha).nextVertex();
		buffer.vertex(x2, y2, 0.0).color(r, g, b, alpha).nextVertex();
		buffer.vertex(x2, y, 0.0).color(r, g, b, alpha).nextVertex();
		buffer.vertex(x, y, 0.0).color(r, g, b, alpha).nextVertex();
	}

	private static void label(TextRenderer text, String label, int x, int y, int width, int height, boolean pressed) {
		float tx = x + (width - text.getWidth(label)) / 2.0F;
		float ty = y + (height - 8) / 2.0F;
		text.draw(label, tx, ty, pressed ? TEXT_PRESSED : TEXT, !pressed);
	}

	private static void mouseLabel(TextRenderer text, String label, String cps, int x, int y, boolean pressed) {
		int color = pressed ? TEXT_PRESSED : TEXT;
		text.draw(label, x + (MOUSE_KEY - text.getWidth(label)) / 2.0F, y + 3, color, !pressed);
		text.draw(cps, x + (MOUSE_KEY - text.getWidth(cps)) / 2.0F, y + 12, color, !pressed);
	}
}
