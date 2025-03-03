
package woowz.lithiumuniverse.command;

@Mod.EventBusSubscriber
public class LuDimensionCommand {

		@SubscribeEvent public static void registerCommand(RegisterCommandsEvent event) {
	event.getDispatcher().register(Commands.literal("lu_dimension")
		.requires(s -> s.hasPermission(3))
		.then(Commands.argument("dimension", StringArgumentType.word()).then(Commands.argument("player", EntityArgument.players()).executes(arguments -> {
    Level world = arguments.getSource().getUnsidedLevel();

    double x = arguments.getSource().getPosition().x();
    double y = arguments.getSource().getPosition().y();
    double z = arguments.getSource().getPosition().z();

    Entity entity = arguments.getSource().getEntity();
    if (entity == null && world instanceof ServerLevel _servLevel)
        entity = FakePlayerFactory.getMinecraft(_servLevel);

    Direction direction = Direction.DOWN;
    if (entity != null)
    	direction = entity.getDirection();

    

    LuDimensionProcedureProcedure.execute(arguments,entity)
;
    return 0;
})))
	);
		}

}

