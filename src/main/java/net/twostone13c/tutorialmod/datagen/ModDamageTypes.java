package net.twostone13c.tutorialmod.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.twostone13c.tutorialmod.TutorialMod;
import org.jspecify.annotations.Nullable;

public class ModDamageTypes {
	public static final ResourceKey<DamageType> STINKY = ResourceKey.create(Registries.DAMAGE_TYPE,
			ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "stinky"));
	
	public static void bootstrap(BootstrapContext<DamageType> context) {
		context.register(STINKY, new DamageType("stinky", 0.1f, DamageEffects.HURT));
	}
	
	public static DamageSource create(Level level, ResourceKey<DamageType> key, @Nullable Entity directEntity,
									  @Nullable Entity causingEntity) {
		return new DamageSource(level
				.registryAccess()
				.lookupOrThrow(Registries.DAMAGE_TYPE)
				.getOrThrow(key),
				directEntity, causingEntity);
	}
}
