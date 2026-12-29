package net.twostone13c.tutorialmod.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.twostone13c.tutorialmod.enchantment.ExpDuplicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Block.class)
public abstract class BlockExperienceMixin {
	@ModifyArg(method = "popExperience(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;I)V",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ExperienceOrb;award(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;I)V"))
	private int tutorialmod$duplicateBlockExperience(int experience, @Local(argsOnly = true) ServerLevel serverLevel) {
		return ExpDuplicator.multiplyMiningExperience(serverLevel, experience);
	}
}