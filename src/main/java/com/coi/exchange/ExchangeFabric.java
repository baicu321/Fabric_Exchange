package com.coi.exchange;

import com.coi.exchange.emc.EMCRegistry;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExchangeFabric implements ModInitializer {
	public static final String MOD_ID = "exchange";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		EMCRegistry.initializeEMC();
	}
}