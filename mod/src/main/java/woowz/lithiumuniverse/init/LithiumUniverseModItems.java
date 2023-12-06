
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.lithiumuniverse.init;

import woowz.lithiumuniverse.item.SpaceCheeseItem;
import woowz.lithiumuniverse.item.ScrapIronIngotItem;
import woowz.lithiumuniverse.item.MoonIronIngotItem;
import woowz.lithiumuniverse.item.DarkSteelIngotItem;
import woowz.lithiumuniverse.item.Alien_IronSwordItem;
import woowz.lithiumuniverse.item.Alien_IronShovelItem;
import woowz.lithiumuniverse.item.Alien_IronPickaxeItem;
import woowz.lithiumuniverse.item.Alien_IronHoeItem;
import woowz.lithiumuniverse.item.Alien_IronAxeItem;
import woowz.lithiumuniverse.item.AlienIronIngotItem;
import woowz.lithiumuniverse.LithiumUniverseMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

public class LithiumUniverseModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, LithiumUniverseMod.MODID);
	public static final RegistryObject<Item> ALIEN_IRON_INGOT = REGISTRY.register("alien_iron_ingot", () -> new AlienIronIngotItem());
	public static final RegistryObject<Item> DARK_STEEL_INGOT = REGISTRY.register("dark_steel_ingot", () -> new DarkSteelIngotItem());
	public static final RegistryObject<Item> ALIEN_IRON_BLOCK = block(LithiumUniverseModBlocks.ALIEN_IRON_BLOCK);
	public static final RegistryObject<Item> DARK_STEEL_BLOCK = block(LithiumUniverseModBlocks.DARK_STEEL_BLOCK);
	public static final RegistryObject<Item> MOON_DIRT = block(LithiumUniverseModBlocks.MOON_DIRT);
	public static final RegistryObject<Item> MOON_SAND = block(LithiumUniverseModBlocks.MOON_SAND);
	public static final RegistryObject<Item> MOON_STONE = block(LithiumUniverseModBlocks.MOON_STONE);
	public static final RegistryObject<Item> MOON_COBBLESTONE = block(LithiumUniverseModBlocks.MOON_COBBLESTONE);
	public static final RegistryObject<Item> ALIEN_IRON_AXE = REGISTRY.register("alien_iron_axe", () -> new Alien_IronAxeItem());
	public static final RegistryObject<Item> ALIEN_IRON_PICKAXE = REGISTRY.register("alien_iron_pickaxe", () -> new Alien_IronPickaxeItem());
	public static final RegistryObject<Item> ALIEN_IRON_SWORD = REGISTRY.register("alien_iron_sword", () -> new Alien_IronSwordItem());
	public static final RegistryObject<Item> ALIEN_IRON_SHOVEL = REGISTRY.register("alien_iron_shovel", () -> new Alien_IronShovelItem());
	public static final RegistryObject<Item> ALIEN_IRON_HOE = REGISTRY.register("alien_iron_hoe", () -> new Alien_IronHoeItem());
	public static final RegistryObject<Item> SCRAP_IRON_BLOCK = block(LithiumUniverseModBlocks.SCRAP_IRON_BLOCK);
	public static final RegistryObject<Item> SCRAP_IRON_INGOT = REGISTRY.register("scrap_iron_ingot", () -> new ScrapIronIngotItem());
	public static final RegistryObject<Item> MOON_IRON_BLOCK = block(LithiumUniverseModBlocks.MOON_IRON_BLOCK);
	public static final RegistryObject<Item> MOON_IRON_INGOT = REGISTRY.register("moon_iron_ingot", () -> new MoonIronIngotItem());
	public static final RegistryObject<Item> MOON_BRICKS = block(LithiumUniverseModBlocks.MOON_BRICKS);
	public static final RegistryObject<Item> MOON_BIG_BRICKS = block(LithiumUniverseModBlocks.MOON_BIG_BRICKS);
	public static final RegistryObject<Item> MOON_CHISELED = block(LithiumUniverseModBlocks.MOON_CHISELED);
	public static final RegistryObject<Item> MOON_STONE_BUTTON = block(LithiumUniverseModBlocks.MOON_STONE_BUTTON);
	public static final RegistryObject<Item> MOON_STONE_PRESSURE_PLATE = block(LithiumUniverseModBlocks.MOON_STONE_PRESSURE_PLATE);
	public static final RegistryObject<Item> MOON_STONE_STAIRS = block(LithiumUniverseModBlocks.MOON_STONE_STAIRS);
	public static final RegistryObject<Item> MOON_STONE_SLAB = block(LithiumUniverseModBlocks.MOON_STONE_SLAB);
	public static final RegistryObject<Item> MOON_STONE_WALL = block(LithiumUniverseModBlocks.MOON_STONE_WALL);
	public static final RegistryObject<Item> MOON_IRON_ORE = block(LithiumUniverseModBlocks.MOON_IRON_ORE);
	public static final RegistryObject<Item> MOON_GOLD_ORE = block(LithiumUniverseModBlocks.MOON_GOLD_ORE);
	public static final RegistryObject<Item> MOON_ALIEN_IRON_ORE = block(LithiumUniverseModBlocks.MOON_ALIEN_IRON_ORE);
	public static final RegistryObject<Item> MOON_DIAMOND_ORE = block(LithiumUniverseModBlocks.MOON_DIAMOND_ORE);
	public static final RegistryObject<Item> LIMESTONE = block(LithiumUniverseModBlocks.LIMESTONE);
	public static final RegistryObject<Item> MARBLE = block(LithiumUniverseModBlocks.MARBLE);
	public static final RegistryObject<Item> QUARTZITE = block(LithiumUniverseModBlocks.QUARTZITE);
	public static final RegistryObject<Item> MOON_ROCK = block(LithiumUniverseModBlocks.MOON_ROCK);
	public static final RegistryObject<Item> SPACE_CHEESE = REGISTRY.register("space_cheese", () -> new SpaceCheeseItem());
	public static final RegistryObject<Item> SPACE_CHEESE_ORE = block(LithiumUniverseModBlocks.SPACE_CHEESE_ORE);

	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
