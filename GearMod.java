package com.gearmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;

public class GearMod implements ModInitializer {
	public static final String MOD_ID = "gearmod";

	@Override
	public void onInitialize() {
		ModItems.init();
		ModBlocks.init();

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(tab -> {
				tab.accept(ModItems.DIRT_SWORD);
				tab.accept(ModItems.OBSIDIAN_SWORD);
				tab.accept(ModItems.DIRT_HELMET);
				tab.accept(ModItems.DIRT_CHESTPLATE);
				tab.accept(ModItems.DIRT_LEGGINGS);
				tab.accept(ModItems.DIRT_BOOTS);
				tab.accept(ModItems.STONE_HELMET);
				tab.accept(ModItems.STONE_CHESTPLATE);
				tab.accept(ModItems.STONE_LEGGINGS);
				tab.accept(ModItems.STONE_BOOTS);
				tab.accept(ModItems.OBSIDIAN_HELMET);
				tab.accept(ModItems.OBSIDIAN_CHESTPLATE);
				tab.accept(ModItems.OBSIDIAN_LEGGINGS);
				tab.accept(ModItems.OBSIDIAN_BOOTS);
		});

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(tab -> {
				tab.accept(ModItems.DIRT_PICKAXE);
				tab.accept(ModItems.DIRT_AXE);
				tab.accept(ModItems.DIRT_SHOVEL);
				tab.accept(ModItems.DIRT_HOE);
				tab.accept(ModItems.OBSIDIAN_PICKAXE);
				tab.accept(ModItems.OBSIDIAN_AXE);
				tab.accept(ModItems.OBSIDIAN_SHOVEL);
				tab.accept(ModItems.OBSIDIAN_HOE);
		});

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(tab -> {
				tab.accept(ModBlocks.DIRT_SLAB.asItem());
				tab.accept(ModBlocks.DIRT_STAIRS.asItem());
				tab.accept(ModBlocks.COMPRESSED_DIRT.asItem());
				tab.accept(ModBlocks.OBSIDIAN_SLAB.asItem());
				tab.accept(ModBlocks.OBSIDIAN_STAIRS.asItem());
				tab.accept(ModBlocks.OBSIDIAN_BRICKS.asItem());
		});
	}
}
