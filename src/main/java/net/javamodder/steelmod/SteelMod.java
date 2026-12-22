package net.javamodder.steelmod;

import net.fabricmc.api.ModInitializer;
import net.javamodder.steelmod.block.ModBlocks;
import net.javamodder.steelmod.item.ModItemGroups;
import net.javamodder.steelmod.item.ModItems;
import net.javamodder.steelmod.util.ModLootTableModifiers;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SteelMod implements ModInitializer {
	public static final String MOD_ID = "steelmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModLootTableModifiers.modifyLootTables();
	}
	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
