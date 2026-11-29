package com.gearmod;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
	public static final Block DIRT_SLAB = register("dirt_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT));
	public static final Block DIRT_STAIRS = register("dirt_stairs", p -> new StairBlock(Blocks.DIRT.defaultBlockState(), p), BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT));
	public static final Block COMPRESSED_DIRT = register("compressed_dirt", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT));
	public static final Block OBSIDIAN_SLAB = register("obsidian_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN));
	public static final Block OBSIDIAN_STAIRS = register("obsidian_stairs", p -> new StairBlock(Blocks.OBSIDIAN.defaultBlockState(), p), BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN));
	public static final Block OBSIDIAN_BRICKS = register("obsidian_bricks", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN));

	public static void init() {
		// Touching this class registers everything above.
	}

	private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties props) {
		ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, ModItems.id(name));
		Block block = factory.apply(props.setId(blockKey));
		Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, ModItems.id(name));
		BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey));
		Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
		return block;
	}
}
