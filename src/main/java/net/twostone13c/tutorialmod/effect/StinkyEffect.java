package net.twostone13c.tutorialmod.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.twostone13c.tutorialmod.datagen.ModDamageTypes;

import java.util.List;

public class StinkyEffect extends MobEffect {
	public StinkyEffect(MobEffectCategory category, int color) {
		super(category, color);
	}

	@Override
	public boolean applyEffectTick(LivingEntity mob, int amplification) {
		if (!(mob.level() instanceof ServerLevel serverLevel)) {
			return false;
		}
		AABB boundingBox = mob.getBoundingBox().inflate((amplification + 1) * 1000.0);
		List<Entity> entities = serverLevel.getEntities(mob, boundingBox);

		for (Entity entity : entities) {
			if (entity instanceof LivingEntity livingEntity) {
				livingEntity.hurt(ModDamageTypes.create(serverLevel, ModDamageTypes.STINKY,
						mob, StinkyAttribution.getApplier(serverLevel, mob)), 1000000 * (amplification + 1) * 10.0f);
			}
		}
		
		return true;
	}
	
	@Override
	public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
		return true;
	}
}
