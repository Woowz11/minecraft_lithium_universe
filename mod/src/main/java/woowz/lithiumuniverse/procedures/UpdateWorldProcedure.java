package woowz.lithiumuniverse.procedures;

import net.minecraftforge.eventbus.api.Event;

import javax.annotation.Nullable;


@Mod.EventBusSubscriber public class UpdateWorldProcedure {
@SubscribeEvent public static void onWorldTick(TickEvent.LevelTickEvent event) {
if (event.phase==TickEvent.Phase.END) {
execute(event,event.level);
}
}
public static void execute(
LevelAccessor world
) {
execute(null,world);
}
private static void execute(
@Nullable Event event,
LevelAccessor world
) {
DayCounterProcedure.execute(world)
;
}
}
