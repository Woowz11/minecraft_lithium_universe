package woowz.lithiumuniverse.procedures;

import net.minecraftforge.eventbus.api.Event;

import javax.annotation.Nullable;


public class DestroyingWorldDefensesProcedure {
public static void execute(
LevelAccessor world
) {
if (!world.isClientSide() && world.getServer() != null)
world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Destroying World Defenses"), false);
}
}
