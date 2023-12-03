package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class DayCounterProcedure {
	@SubscribeEvent
	public static void onWorldTick(TickEvent.LevelTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			execute(event, event.level);
		}
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		if (LithiumUniverseModVariables.MapVariables.get(world).OldCurrentWorldTime > world.dayTime() - Math.round(world.dayTime() / 24000) * 24000) {
			LithiumUniverseModVariables.MapVariables.get(world).Day = LithiumUniverseModVariables.MapVariables.get(world).Day + 1;
			LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal(("Day: " + LithiumUniverseModVariables.MapVariables.get(world).Day)), false);
		}
		LithiumUniverseModVariables.MapVariables.get(world).OldCurrentWorldTime = world.dayTime() - Math.round(world.dayTime() / 24000) * 24000;
		LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
	}
}
