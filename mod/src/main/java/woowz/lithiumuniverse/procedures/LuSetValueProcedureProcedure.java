package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import org.checkerframework.checker.units.qual.s;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import java.util.HashMap;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;

public class LuSetValueProcedureProcedure {
	public static void execute(LevelAccessor world, CommandContext<CommandSourceStack> arguments, Entity entity, HashMap cmdparams) {
		if (entity == null || cmdparams == null)
			return;
		double result_number = 0;
		boolean result_bool = false;
		boolean find = false;
		boolean set = false;
		String result = "";
		String show = "";
		if ((cmdparams.containsKey("2") ? cmdparams.get("2").toString() : "").length() == 0) {
			if ((cmdparams.containsKey("1") ? cmdparams.get("1").toString() : "").length() != 0) {
				set = true;
				result = (cmdparams.containsKey("1") ? cmdparams.get("1").toString() : "").toLowerCase();
				result_bool = ((cmdparams.containsKey("1") ? cmdparams.get("1").toString() : "").toLowerCase()).equals("true") ? true : false;
				result_number = new Object() {
					double convert(String s) {
						try {
							return Double.parseDouble(s.trim());
						} catch (Exception e) {
						}
						return 0;
					}
				}.convert((cmdparams.containsKey("1") ? cmdparams.get("1").toString() : "").toLowerCase());
				if (((StringArgumentType.getString(arguments, "valuename")).toLowerCase()).equals("day")) {
					find = true;
					LithiumUniverseModVariables.MapVariables.get(world).Day = result_number;
					LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
					result = result_number + "";
				}
				if (((StringArgumentType.getString(arguments, "valuename")).toLowerCase()).equals("modstart")) {
					find = true;
					LithiumUniverseModVariables.MapVariables.get(world).StartModDay = result_number;
					LithiumUniverseModVariables.MapVariables.get(world).syncData(world);
					result = result_number + "";
				}
			} else {
				if (((StringArgumentType.getString(arguments, "valuename")).toLowerCase()).equals("day")) {
					find = true;
					show = LithiumUniverseModVariables.MapVariables.get(world).Day + "";
				}
				if (((StringArgumentType.getString(arguments, "valuename")).toLowerCase()).equals("modstart")) {
					find = true;
					show = LithiumUniverseModVariables.MapVariables.get(world).StartModDay + "";
				}
			}
			if (find) {
				if (set) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("\u00A7eThe " + ("[" + (StringArgumentType.getString(arguments, "valuename")).toLowerCase() + "]") + " variable is now " + ("[" + (result).toLowerCase() + "]"))), false);
				} else {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("\u00A7eVariable " + ("[" + (StringArgumentType.getString(arguments, "valuename")).toLowerCase() + "]") + " is " + ("[" + (show).toLowerCase() + "]"))), false);
				}
			} else {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal(("\u00A7cLU variable named " + ("[" + (StringArgumentType.getString(arguments, "valuename")).toLowerCase() + "]") + " was not found!")), false);
			}
		} else {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7cA command cannot contain more than 2 variables!"), false);
		}
	}
}
