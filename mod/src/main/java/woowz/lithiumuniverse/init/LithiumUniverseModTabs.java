
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.lithiumuniverse.init;

import woowz.lithiumuniverse.LithiumUniverseMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

public class LithiumUniverseModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LithiumUniverseMod.MODID);
	public static final RegistryObject<CreativeModeTab> LUBLOCKS = REGISTRY.register("lublocks",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.lithium_universe.lublocks")).icon(() -> new ItemStack(Blocks.STONE)).displayItems((parameters, tabData) -> {
				tabData.accept(LithiumUniverseModBlocks.ALIEN_IRON_BLOCK.get().asItem());
				tabData.accept(LithiumUniverseModBlocks.DARK_STEEL_BLOCK.get().asItem());
				tabData.accept(LithiumUniverseModBlocks.MOON_DIRT.get().asItem());
				tabData.accept(LithiumUniverseModBlocks.MOON_SAND.get().asItem());
				tabData.accept(LithiumUniverseModBlocks.MOON_STONE.get().asItem());
				tabData.accept(LithiumUniverseModBlocks.MOON_COBBLESTONE.get().asItem());
				tabData.accept(LithiumUniverseModBlocks.SCRAP_IRON_BLOCK.get().asItem());
				tabData.accept(LithiumUniverseModBlocks.MOON_IRON_BLOCK.get().asItem());
			})

					.build());
	public static final RegistryObject<CreativeModeTab> LU_ITEMS = REGISTRY.register("lu_items",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.lithium_universe.lu_items")).icon(() -> new ItemStack(Items.IRON_INGOT)).displayItems((parameters, tabData) -> {
				tabData.accept(LithiumUniverseModItems.ALIEN_IRON_INGOT.get());
				tabData.accept(LithiumUniverseModItems.DARK_STEEL_INGOT.get());
				tabData.accept(LithiumUniverseModItems.SCRAP_IRON_INGOT.get());
				tabData.accept(LithiumUniverseModItems.MOON_IRON_INGOT.get());
			})

					.build());
	public static final RegistryObject<CreativeModeTab> LU_INTERACTIVE_ITEMS = REGISTRY.register("lu_interactive_items",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.lithium_universe.lu_interactive_items")).icon(() -> new ItemStack(Items.REPEATER)).displayItems((parameters, tabData) -> {
				tabData.accept(LithiumUniverseModItems.ALIEN_IRON_AXE.get());
				tabData.accept(LithiumUniverseModItems.ALIEN_IRON_PICKAXE.get());
				tabData.accept(LithiumUniverseModItems.ALIEN_IRON_SWORD.get());
				tabData.accept(LithiumUniverseModItems.ALIEN_IRON_SHOVEL.get());
				tabData.accept(LithiumUniverseModItems.ALIEN_IRON_HOE.get());
			})

					.build());
}
