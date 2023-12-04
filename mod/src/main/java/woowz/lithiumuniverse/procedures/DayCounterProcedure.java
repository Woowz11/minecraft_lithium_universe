package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import net.minecraft.world.level.LevelAccessor;

public class DayCounterProcedure {
	public static void execute(LevelAccessor world) {
		if (LithiumUniverseModVariables.MapVariables.get(world).OldCurrentWorldTime > world.dayTime() - Math.round(world.dayTime() / 24000) * 24000) {
			LithiumUniverseModVariables.MapVariables.get(world).Day = LithiumUniverseModVariables.MapVariables.get(world).Day + 1;
			LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
			if (LithiumUniverseModVariables.MapVariables.get(world).Day >= LithiumUniverseModVariables.MapVariables.get(world).StartModDay) {
				LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD = LithiumUniverseModVariables.MapVariables.get(world).Day - LithiumUniverseModVariables.MapVariables.get(world).StartModDay;
				LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
			}
			LithiumUniverseModVariables.MapVariables.get(world).RandomSeedDay1 = Math.round(Math.random() * 10000);
			LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
		}
		LithiumUniverseModVariables.MapVariables.get(world).OldCurrentWorldTime = world.dayTime() - Math.round(world.dayTime() / 24000) * 24000;
		LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
		if (LithiumUniverseModVariables.MapVariables.get(world).Day >= LithiumUniverseModVariables.MapVariables.get(world).StartModDay) {
			if (!LithiumUniverseModVariables.MapVariables.get(world).DestroyedWorldDefenses) {
				DestroyingWorldDefensesProcedure.execute(world);
				LithiumUniverseModVariables.MapVariables.get(world).DestroyedWorldDefenses = true;
				LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
			}
		} else {
			if (LithiumUniverseModVariables.MapVariables.get(world).DestroyedWorldDefenses) {
				LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD = 0;
				LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
				LithiumUniverseModVariables.MapVariables.get(world).DestroyedWorldDefenses = false;
				LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
			}
		}
	}
}
