package com.gearmod;

import java.util.Map;
import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;

public class ModItems {
	// ---- tags (files live in src/main/resources/data/gearmod/tags/...)
	public static final TagKey<Block> INCORRECT_FOR_DIRT_TOOL = TagKey.create(Registries.BLOCK, id("incorrect_for_dirt_tool"));
	public static final TagKey<Block> INCORRECT_FOR_OBSIDIAN_TOOL = TagKey.create(Registries.BLOCK, id("incorrect_for_obsidian_tool"));
	public static final TagKey<Item> REPAIRS_DIRT = TagKey.create(Registries.ITEM, id("repairs_dirt"));
	public static final TagKey<Item> REPAIRS_STONE = TagKey.create(Registries.ITEM, id("repairs_stone"));
	public static final TagKey<Item> REPAIRS_OBSIDIAN = TagKey.create(Registries.ITEM, id("repairs_obsidian"));

	// ---- tool materials: block tag, durability, speed, attack bonus, enchantability, repair tag
	public static final ToolMaterial DIRT_TOOLS = new ToolMaterial(INCORRECT_FOR_DIRT_TOOL, 40, 2.0F, 0.0F, 5, REPAIRS_DIRT);
	public static final ToolMaterial OBSIDIAN_TOOLS = new ToolMaterial(INCORRECT_FOR_OBSIDIAN_TOOL, 2000, 7.5F, 3.0F, 12, REPAIRS_OBSIDIAN);

	// ---- armor materials
	public static final int DIRT_BASE = 5;
	public static final int STONE_BASE = 11;
	public static final int OBSIDIAN_BASE = 40;

	public static final ResourceKey<EquipmentAsset> DIRT_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, id("dirt"));
	public static final ResourceKey<EquipmentAsset> STONE_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, id("stone"));
	public static final ResourceKey<EquipmentAsset> OBSIDIAN_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, id("obsidian"));

	public static final ArmorMaterial DIRT_ARMOR = new ArmorMaterial(DIRT_BASE,
			Map.of(ArmorType.HELMET, 1, ArmorType.CHESTPLATE, 3, ArmorType.LEGGINGS, 2, ArmorType.BOOTS, 1),
			5, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, REPAIRS_DIRT, DIRT_ASSET);
	public static final ArmorMaterial STONE_ARMOR = new ArmorMaterial(STONE_BASE,
			Map.of(ArmorType.HELMET, 2, ArmorType.CHESTPLATE, 5, ArmorType.LEGGINGS, 4, ArmorType.BOOTS, 2),
			5, SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F, REPAIRS_STONE, STONE_ASSET);
	public static final ArmorMaterial OBSIDIAN_ARMOR = new ArmorMaterial(OBSIDIAN_BASE,
			Map.of(ArmorType.HELMET, 3, ArmorType.CHESTPLATE, 8, ArmorType.LEGGINGS, 6, ArmorType.BOOTS, 3),
			12, SoundEvents.ARMOR_EQUIP_DIAMOND, 3.0F, 0.1F, REPAIRS_OBSIDIAN, OBSIDIAN_ASSET);

	// ---- items
	public static final Item DIRT_SWORD = register("dirt_sword", Item::new, new Item.Properties().sword(DIRT_TOOLS, 3.0F, -2.4F));
	public static final Item DIRT_PICKAXE = register("dirt_pickaxe", Item::new, new Item.Properties().pickaxe(DIRT_TOOLS, 1.0F, -2.8F));
	public static final Item DIRT_AXE = register("dirt_axe", s -> new AxeItem(DIRT_TOOLS, 5.0F, -3.0F, s), new Item.Properties());
	public static final Item DIRT_SHOVEL = register("dirt_shovel", s -> new ShovelItem(DIRT_TOOLS, 1.5F, -3.0F, s), new Item.Properties());
	public static final Item DIRT_HOE = register("dirt_hoe", s -> new HoeItem(DIRT_TOOLS, 0.0F, -1.0F, s), new Item.Properties());
	public static final Item OBSIDIAN_SWORD = register("obsidian_sword", Item::new, new Item.Properties().sword(OBSIDIAN_TOOLS, 3.0F, -2.4F));
	public static final Item OBSIDIAN_PICKAXE = register("obsidian_pickaxe", Item::new, new Item.Properties().pickaxe(OBSIDIAN_TOOLS, 1.0F, -2.8F));
	public static final Item OBSIDIAN_AXE = register("obsidian_axe", s -> new AxeItem(OBSIDIAN_TOOLS, 5.0F, -3.0F, s), new Item.Properties());
	public static final Item OBSIDIAN_SHOVEL = register("obsidian_shovel", s -> new ShovelItem(OBSIDIAN_TOOLS, 1.5F, -3.0F, s), new Item.Properties());
	public static final Item OBSIDIAN_HOE = register("obsidian_hoe", s -> new HoeItem(OBSIDIAN_TOOLS, 0.0F, -1.0F, s), new Item.Properties());
	public static final Item DIRT_HELMET = register("dirt_helmet", Item::new, new Item.Properties().humanoidArmor(DIRT_ARMOR, ArmorType.HELMET).durability(ArmorType.HELMET.getDurability(DIRT_BASE)));
	public static final Item DIRT_CHESTPLATE = register("dirt_chestplate", Item::new, new Item.Properties().humanoidArmor(DIRT_ARMOR, ArmorType.CHESTPLATE).durability(ArmorType.CHESTPLATE.getDurability(DIRT_BASE)));
	public static final Item DIRT_LEGGINGS = register("dirt_leggings", Item::new, new Item.Properties().humanoidArmor(DIRT_ARMOR, ArmorType.LEGGINGS).durability(ArmorType.LEGGINGS.getDurability(DIRT_BASE)));
	public static final Item DIRT_BOOTS = register("dirt_boots", Item::new, new Item.Properties().humanoidArmor(DIRT_ARMOR, ArmorType.BOOTS).durability(ArmorType.BOOTS.getDurability(DIRT_BASE)));
	public static final Item STONE_HELMET = register("stone_helmet", Item::new, new Item.Properties().humanoidArmor(STONE_ARMOR, ArmorType.HELMET).durability(ArmorType.HELMET.getDurability(STONE_BASE)));
	public static final Item STONE_CHESTPLATE = register("stone_chestplate", Item::new, new Item.Properties().humanoidArmor(STONE_ARMOR, ArmorType.CHESTPLATE).durability(ArmorType.CHESTPLATE.getDurability(STONE_BASE)));
	public static final Item STONE_LEGGINGS = register("stone_leggings", Item::new, new Item.Properties().humanoidArmor(STONE_ARMOR, ArmorType.LEGGINGS).durability(ArmorType.LEGGINGS.getDurability(STONE_BASE)));
	public static final Item STONE_BOOTS = register("stone_boots", Item::new, new Item.Properties().humanoidArmor(STONE_ARMOR, ArmorType.BOOTS).durability(ArmorType.BOOTS.getDurability(STONE_BASE)));
	public static final Item OBSIDIAN_HELMET = register("obsidian_helmet", Item::new, new Item.Properties().humanoidArmor(OBSIDIAN_ARMOR, ArmorType.HELMET).durability(ArmorType.HELMET.getDurability(OBSIDIAN_BASE)));
	public static final Item OBSIDIAN_CHESTPLATE = register("obsidian_chestplate", Item::new, new Item.Properties().humanoidArmor(OBSIDIAN_ARMOR, ArmorType.CHESTPLATE).durability(ArmorType.CHESTPLATE.getDurability(OBSIDIAN_BASE)));
	public static final Item OBSIDIAN_LEGGINGS = register("obsidian_leggings", Item::new, new Item.Properties().humanoidArmor(OBSIDIAN_ARMOR, ArmorType.LEGGINGS).durability(ArmorType.LEGGINGS.getDurability(OBSIDIAN_BASE)));
	public static final Item OBSIDIAN_BOOTS = register("obsidian_boots", Item::new, new Item.Properties().humanoidArmor(OBSIDIAN_ARMOR, ArmorType.BOOTS).durability(ArmorType.BOOTS.getDurability(OBSIDIAN_BASE)));

	public static void init() {
		// Touching this class registers everything above.
	}

	static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(GearMod.MOD_ID, path);
	}

	private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id(name));
		return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(props.setId(key)));
	}
}
