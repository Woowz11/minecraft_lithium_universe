
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.lithiumuniverse.init;

import woowz.lithiumuniverse.world.features.ores.MoonSandFeature;
import woowz.lithiumuniverse.world.features.ores.MoonDirtFeature;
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
}
