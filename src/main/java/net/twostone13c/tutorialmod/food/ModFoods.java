package net.twostone13c.tutorialmod.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
	public static final FoodProperties STRAWBERRY = new FoodProperties.Builder()
			.nutrition(3)
			.saturationModifier(1)
			.effect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 1000), 1.0F)
			.effect(new MobEffectInstance(MobEffects.HEAL, 1000), 1.0F)
			.effect(new MobEffectInstance(MobEffects.REGENERATION, 1000), 1.0F)
			.effect(new MobEffectInstance(MobEffects.ABSORPTION, 1000), 1.0F)
			.build();

	public static final FoodProperties HONEY_BERRIES = new FoodProperties.Builder()
			.nutrition(5)
			.saturationModifier(1)
			.build();
}
