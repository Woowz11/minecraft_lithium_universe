
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.lithiumuniverse.init;

import woowz.lithiumuniverse.world.features.ores.SpaceCheeseOreFeature;
import woowz.lithiumuniverse.world.features.ores.QuartziteFeature;
import woowz.lithiumuniverse.world.features.ores.MoonSandFeature;
import woowz.lithiumuniverse.world.features.ores.MoonIronOreFeature;
import woowz.lithiumuniverse.world.features.ores.MoonGoldOreFeature;
import woowz.lithiumuniverse.world.features.ores.MoonDirtFeature;
import woowz.lithiumuniverse.world.features.ores.MoonDiamondOreFeature;
import woowz.lithiumuniverse.world.features.ores.MoonAlienIronOreFeature;
import woowz.lithiumuniverse.world.features.ores.MarbleFeature;
import woowz.lithiumuniverse.world.features.ores.LimestoneFeature;
import woowz.lithiumuniverse.world.features.StoreGenerationInMoonFeature;
import woowz.lithiumuniverse.world.features.MoonCraterFeature;
import woowz.lithiumuniverse.LithiumUniverseMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;

import net.minecraft.world.level.levelgen.feature.Feature;

@Mod.EventBusSubscriber
public class LithiumUniverseModFeatures {
	public static final DeferredRegister<Feature<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.FEATURES, LithiumUniverseMod.MODID);
	public static final RegistryObject<Feature<?>> MOON_DIRT = REGISTRY.register("moon_dirt", MoonDirtFeature::new);
	public static final RegistryObject<Feature<?>> MOON_SAND = REGISTRY.register("moon_sand", MoonSandFeature::new);
	public static final RegistryObject<Feature<?>> MOON_CRATER = REGISTRY.register("moon_crater", MoonCraterFeature::new);
	public static final RegistryObject<Feature<?>> MOON_IRON_ORE = REGISTRY.register("moon_iron_ore", MoonIronOreFeature::new);
	public static final RegistryObject<Feature<?>> MOON_GOLD_ORE = REGISTRY.register("moon_gold_ore", MoonGoldOreFeature::new);
	public static final RegistryObject<Feature<?>> MOON_ALIEN_IRON_ORE = REGISTRY.register("moon_alien_iron_ore", MoonAlienIronOreFeature::new);
	public static final RegistryObject<Feature<?>> MOON_DIAMOND_ORE = REGISTRY.register("moon_diamond_ore", MoonDiamondOreFeature::new);
	public static final RegistryObject<Feature<?>> STORE_GENERATION_IN_MOON = REGISTRY.register("store_generation_in_moon", StoreGenerationInMoonFeature::new);
	public static final RegistryObject<Feature<?>> LIMESTONE = REGISTRY.register("limestone", LimestoneFeature::new);
	public static final RegistryObject<Feature<?>> MARBLE = REGISTRY.register("marble", MarbleFeature::new);
	public static final RegistryObject<Feature<?>> QUARTZITE = REGISTRY.register("quartzite", QuartziteFeature::new);
	public static final RegistryObject<Feature<?>> SPACE_CHEESE_ORE = REGISTRY.register("space_cheese_ore", SpaceCheeseOreFeature::new);
}
