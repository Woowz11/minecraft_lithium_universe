
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.lithiumuniverse.init;

import woowz.lithiumuniverse.block.ScrapIronBlockBlock;
import woowz.lithiumuniverse.block.MoonStoneBlock;
import woowz.lithiumuniverse.block.MoonSandBlock;
import woowz.lithiumuniverse.block.MoonIronBlockBlock;
import woowz.lithiumuniverse.block.MoonDirtBlock;
import woowz.lithiumuniverse.block.MoonCobblestoneBlock;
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
}
