package net.twostone13c.tutorialmod.effect;

import net.fabricmc.fabric.api.entity.event.v1.effect.FabricMobEffect;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.twostone13c.tutorialmod.datagen.ModDamageTypes;

import java.util.List;

public class StinkyEffect extends MobEffect implements FabricMobEffect {
	public StinkyEffect(MobEffectCategory category, int color) {
		super(category, color);
	}

	@Override
	public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
		AABB boundingBox = mob.getBoundingBox().inflate((amplification + 1) * 1000.0);
		List<Entity> entities = serverLevel.getEntities(mob, boundingBox);

		for (Entity entity : entities) {
			if (entity instanceof LivingEntity livingEntity) {
				livingEntity.hurtServer(serverLevel, ModDamageTypes.create(serverLevel, ModDamageTypes.STINKY,
						mob, StinkyAttribution.getApplier(serverLevel, mob)), 1000000 * (amplification + 1) * 10.0f);
			}
		}

		return super.applyEffectTick(serverLevel, mob, amplification);
	}
	
	@Override
	public void onEffectRemoved(MobEffectInstance effectInstance, LivingEntity entity) {
		entity.removeAttached(StinkyAttribution.APPLIER);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
		return true;
	}
}
