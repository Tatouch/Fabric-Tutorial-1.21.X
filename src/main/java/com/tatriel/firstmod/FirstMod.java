package com.tatriel.firstmod;

import com.tatriel.firstmod.block.ModBlocks;
import com.tatriel.firstmod.item.ModItemGroups;
import com.tatriel.firstmod.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// just a comment
public class FirstMod implements ModInitializer {
	public static final String MOD_ID = "firstmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();


		ModItems.registerModItems();
		ModBlocks.registerBlocks();
	}
}