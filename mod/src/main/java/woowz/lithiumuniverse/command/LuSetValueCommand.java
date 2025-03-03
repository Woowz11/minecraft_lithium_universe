
package woowz.lithiumuniverse.command;

@Mod.EventBusSubscriber
public class LuSetValueCommand {

		@SubscribeEvent public static void registerCommand(RegisterCommandsEvent event) {
	event.getDispatcher().register(Commands.literal("lu_value")
		.requires(s -> s.hasPermission(3))
		.then(Commands.argument("valuename", StringArgumentType.word()).then(Commands.argument("arguments", StringArgumentType.greedyString()).executes(arguments -> {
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

    HashMap<String, String> cmdparams = new HashMap<>();
    int index = -1;
    for (String param : arguments.getInput().split("\\s+")) {
        if (index >= 0)
            cmdparams.put(Integer.toString(index), param);
        index++;
    }

    

    LuSetValueProcedureProcedure.execute(world,arguments,entity,cmdparams)
;
    return 0;
}))
.executes(arguments -> {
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

    HashMap<String, String> cmdparams = new HashMap<>();
    int index = -1;
    for (String param : arguments.getInput().split("\\s+")) {
        if (index >= 0)
            cmdparams.put(Integer.toString(index), param);
        index++;
    }

    

    LuSetValueProcedureProcedure.execute(world,arguments,entity,cmdparams)
;
    return 0;
}))
	);
		}

}

