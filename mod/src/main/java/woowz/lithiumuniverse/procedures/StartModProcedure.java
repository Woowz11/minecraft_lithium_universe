package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.PlayerEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class StartModProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity().level());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		if (!LithiumUniverseModVariables.MapVariables.get(world).ModLoaded) {
			LithiumUniverseModVariables.MapVariables.get(world).StartModDay = Math.round(5 + Math.random() * 15);
			LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal(("ModStart: " + LithiumUniverseModVariables.MapVariables.get(world).StartModDay)), false);
			LithiumUniverseModVariables.MapVariables.get(world).ModLoaded = true;
			LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
		}
	}
}
