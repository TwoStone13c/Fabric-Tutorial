package net.twostone13c.tutorialmod.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.twostone13c.tutorialmod.enchantment.ExpDuplicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Block.class)
public abstract class BlockExperienceMixin {
	@WrapOperation(method = "popExperience(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;I)V",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ExperienceOrb;award(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;I)V"))
	private void tutorialmod$grantBlockExperience(ServerLevel serverLevel, Vec3 position, int experience,
												  Operation<Void> original) {
		if (!ExpDuplicator.grantMiningExperience(serverLevel, experience)) {
			original.call(serverLevel, position, experience);
		}
	}
}