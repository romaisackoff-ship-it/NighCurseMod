package ru.riokartus.nighcurse;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.riokartus.nighcurse.effect.ModEffects;
import ru.riokartus.nighcurse.effect.custom.SunLight;

public class NighCurse implements ModInitializer {
	public static final String MOD_ID = "nighcurse";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModEffects.registerEffects();
		SunLight.register();






		LOGGER.info("Hello Fabric world!");
	}
}