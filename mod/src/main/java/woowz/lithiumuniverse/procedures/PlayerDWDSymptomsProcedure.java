package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.BlockPos;

public class PlayerDWDSymptomsProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double power = 0;
		if (PlayerInSurvivalProcedure.execute(entity)) {
			if (world.canSeeSkyFromBelowWater(BlockPos.containing(x, y, z))) {
				power = 5 - LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD;
				if (power > 0) {
					if (Math.random() < 0.05 * (power / 5)) {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0, true, false));
					}
				}
			}
		}
	}
}
