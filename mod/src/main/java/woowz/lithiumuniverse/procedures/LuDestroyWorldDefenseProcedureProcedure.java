package woowz.lithiumuniverse.procedures;

import net.minecraftforge.eventbus.api.Event;

import javax.annotation.Nullable;


public class LuDestroyWorldDefenseProcedureProcedure {
public static void execute(
LevelAccessor world
) {
LithiumUniverseModVariables.MapVariables.get(world).Day = LithiumUniverseModVariables.MapVariables.get(world).StartModDay;
LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
}
}
