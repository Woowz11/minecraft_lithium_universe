package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import net.minecraft.world.level.LevelAccessor;

public class DayCounterProcedure {
	public static void execute(LevelAccessor world) {
		if (LithiumUniverseModVariables.MapVariables.get(world).OldCurrentWorldTime > world.dayTime() - Math.round(world.dayTime() / 24000) * 24000) {
			LithiumUniverseModVariables.MapVariables.get(world).Day = LithiumUniverseModVariables.MapVariables.get(world).Day + 1;
			LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
		}
		LithiumUniverseModVariables.MapVariables.get(world).OldCurrentWorldTime = world.dayTime() - Math.round(world.dayTime() / 24000) * 24000;
		LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
	}
}
