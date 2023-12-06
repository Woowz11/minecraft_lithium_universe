
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.lithiumuniverse.init;

import woowz.lithiumuniverse.block.SpaceCheeseOreBlock;
import woowz.lithiumuniverse.block.ScrapIronBlockBlock;
import woowz.lithiumuniverse.block.QuartziteBlock;
import woowz.lithiumuniverse.block.MoonStoneWallBlock;
import woowz.lithiumuniverse.block.MoonStoneStairsBlock;
import woowz.lithiumuniverse.block.MoonStoneSlabBlock;
import woowz.lithiumuniverse.block.MoonStonePlateBlock;
import woowz.lithiumuniverse.block.MoonStoneButtonBlock;
import woowz.lithiumuniverse.block.MoonStoneBlock;
import woowz.lithiumuniverse.block.MoonSandBlock;
import woowz.lithiumuniverse.block.MoonRockBlock;
import woowz.lithiumuniverse.block.MoonIronOreBlock;
import woowz.lithiumuniverse.block.MoonIronBlockBlock;
import woowz.lithiumuniverse.block.MoonGoldOreBlock;
import woowz.lithiumuniverse.block.MoonDirtBlock;
import woowz.lithiumuniverse.block.MoonDiamondOreBlock;
import woowz.lithiumuniverse.block.MoonCobblestoneBlock;
import woowz.lithiumuniverse.block.MoonChiseledBlock;
import woowz.lithiumuniverse.block.MoonBricksBlock;
import woowz.lithiumuniverse.block.MoonBigBricksBlock;
import woowz.lithiumuniverse.block.MoonAlienIronOreBlock;
import woowz.lithiumuniverse.block.MarbleBlock;
import woowz.lithiumuniverse.block.LimestoneBlock;
import woowz.lithiumuniverse.block.DarkSteelBlockBlock;
import woowz.lithiumuniverse.block.AlienIronBlockBlock;
import woowz.lithiumuniverse.LithiumUniverseMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

public class LithiumUniverseModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, LithiumUniverseMod.MODID);
	public static final RegistryObject<Block> ALIEN_IRON_BLOCK = REGISTRY.register("alien_iron_block", () -> new AlienIronBlockBlock());
	public static final RegistryObject<Block> DARK_STEEL_BLOCK = REGISTRY.register("dark_steel_block", () -> new DarkSteelBlockBlock());
	public static final RegistryObject<Block> MOON_DIRT = REGISTRY.register("moon_dirt", () -> new MoonDirtBlock());
	public static final RegistryObject<Block> MOON_SAND = REGISTRY.register("moon_sand", () -> new MoonSandBlock());
	public static final RegistryObject<Block> MOON_STONE = REGISTRY.register("moon_stone", () -> new MoonStoneBlock());
	public static final RegistryObject<Block> MOON_COBBLESTONE = REGISTRY.register("moon_cobblestone", () -> new MoonCobblestoneBlock());
	public static final RegistryObject<Block> SCRAP_IRON_BLOCK = REGISTRY.register("scrap_iron_block", () -> new ScrapIronBlockBlock());
	public static final RegistryObject<Block> MOON_IRON_BLOCK = REGISTRY.register("moon_iron_block", () -> new MoonIronBlockBlock());
	public static final RegistryObject<Block> MOON_BRICKS = REGISTRY.register("moon_bricks", () -> new MoonBricksBlock());
	public static final RegistryObject<Block> MOON_BIG_BRICKS = REGISTRY.register("moon_big_bricks", () -> new MoonBigBricksBlock());
	public static final RegistryObject<Block> MOON_CHISELED = REGISTRY.register("moon_chiseled", () -> new MoonChiseledBlock());
	public static final RegistryObject<Block> MOON_STONE_BUTTON = REGISTRY.register("moon_stone_button", () -> new MoonStoneButtonBlock());
	public static final RegistryObject<Block> MOON_STONE_PRESSURE_PLATE = REGISTRY.register("moon_stone_pressure_plate", () -> new MoonStonePlateBlock());
	public static final RegistryObject<Block> MOON_STONE_STAIRS = REGISTRY.register("moon_stone_stairs", () -> new MoonStoneStairsBlock());
	public static final RegistryObject<Block> MOON_STONE_SLAB = REGISTRY.register("moon_stone_slab", () -> new MoonStoneSlabBlock());
	public static final RegistryObject<Block> MOON_STONE_WALL = REGISTRY.register("moon_stone_wall", () -> new MoonStoneWallBlock());
	public static final RegistryObject<Block> MOON_IRON_ORE = REGISTRY.register("moon_iron_ore", () -> new MoonIronOreBlock());
	public static final RegistryObject<Block> MOON_GOLD_ORE = REGISTRY.register("moon_gold_ore", () -> new MoonGoldOreBlock());
	public static final RegistryObject<Block> MOON_ALIEN_IRON_ORE = REGISTRY.register("moon_alien_iron_ore", () -> new MoonAlienIronOreBlock());
	public static final RegistryObject<Block> MOON_DIAMOND_ORE = REGISTRY.register("moon_diamond_ore", () -> new MoonDiamondOreBlock());
	public static final RegistryObject<Block> LIMESTONE = REGISTRY.register("limestone", () -> new LimestoneBlock());
	public static final RegistryObject<Block> MARBLE = REGISTRY.register("marble", () -> new MarbleBlock());
	public static final RegistryObject<Block> QUARTZITE = REGISTRY.register("quartzite", () -> new QuartziteBlock());
	public static final RegistryObject<Block> MOON_ROCK = REGISTRY.register("moon_rock", () -> new MoonRockBlock());
	public static final RegistryObject<Block> SPACE_CHEESE_ORE = REGISTRY.register("space_cheese_ore", () -> new SpaceCheeseOreBlock());
}
