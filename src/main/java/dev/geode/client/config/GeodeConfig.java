package dev.geode.client.config;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import dev.geode.client.GeodeClient;

/** Plain JSON config at config/geodeclient.json. Read once at startup; fields are read directly on hot paths. */
public final class GeodeConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final File FILE = new File("config", "geodeclient.json");

	public static Values V = new Values();

	public static final class Values {
		// Performance
		public int entityRenderDistance = 64;      // blocks; living entities beyond this are not rendered
		public int tileEntityRenderDistance = 48;  // blocks; chests, signs, skulls, banners
		public int maxParticles = 1000;            // vanilla allows 4000 per layer
		public boolean hideArmorStands = false;
		public int unfocusedFps = 15;              // fps cap when the window is not focused, 0 = off
		public int menuFps = 60;                   // fps cap on menus with no world, 0 = off
		// HUD
		public boolean showFps = true;
		public boolean showCps = true;
		public boolean showKeystrokes = true;
		public boolean toggleSprint = true;
		public int hudX = 4, hudY = 4;
		public int keystrokesX = 4, keystrokesY = 40;
	}

	private GeodeConfig() {}

	public static void load() {
		if (FILE.isFile()) {
			try (Reader r = new FileReader(FILE)) {
				Values v = GSON.fromJson(r, Values.class);
				if (v != null) V = v;
			} catch (Exception e) {
				GeodeClient.LOGGER.warn("Could not read config, using defaults", e);
			}
		}
		save();
	}

	public static void save() {
		FILE.getParentFile().mkdirs();
		try (Writer w = new FileWriter(FILE)) {
			GSON.toJson(V, w);
		} catch (Exception e) {
			GeodeClient.LOGGER.warn("Could not write config", e);
		}
	}
}
