package dev.geode.client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.ornithemc.osl.entrypoints.api.client.ClientModInitializer;

import dev.geode.client.config.GeodeConfig;

public class GeodeClient implements ClientModInitializer {
	public static final String ID = "geodeclient";
	public static final Logger LOGGER = LogManager.getLogger("Geode Client");

	@Override
	public void initClient() {
		GeodeConfig.load();
		LOGGER.info("Geode Client loaded");
	}
}
