package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import net.minecraft.world.level.LevelAccessor;

public class LuDestroyWorldDefenseProcedureProcedure {
	public static void execute(LevelAccessor world) {
		LithiumUniverseModVariables.MapVariables.get(world).Day = LithiumUniverseModVariables.MapVariables.get(world).StartModDay;
		LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
	}
}
