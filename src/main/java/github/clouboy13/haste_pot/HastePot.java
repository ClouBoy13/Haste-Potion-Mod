package github.clouboy13.haste_pot;

import github.clouboy13.haste_pot.init.Iteminit;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HastePot implements ModInitializer {
	public static final String MOD_ID = "haste_pot";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Loading...");
		Iteminit.load();
	}

	public static Identifier id(String path){
		return Identifier.of(MOD_ID, path);
	}
}