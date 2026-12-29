package net.twostone13c.tutorialmod.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.twostone13c.tutorialmod.enchantment.ExpDuplicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class MobExperienceMixin {
	@WrapOperation(method = "dropExperience(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;)V",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ExperienceOrb;award(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;I)V"))
	private void tutorialmod$grantMobExperience(ServerLevel serverLevel, Vec3 position, int experience,
												Operation<Void> original, @Local(argsOnly = true) Entity source) {
		if (!ExpDuplicator.grantMobExperience(serverLevel, source, experience)) {
			original.call(serverLevel, position, experience);
		}
	}
}