package net.twostone13c.tutorialmod.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.twostone13c.tutorialmod.enchantment.ExpDuplicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class MobExperienceMixin {
	@ModifyExpressionValue(method = "dropExperience(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;)V",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getExperienceReward(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;)I"))
	private int tutorialmod$duplicateMobExperience(int experience, @Local(argsOnly = true) ServerLevel serverLevel,
												   @Local(argsOnly = true) Entity source) {
		return ExpDuplicator.multiplyExperience(serverLevel, source, experience);
	}
}