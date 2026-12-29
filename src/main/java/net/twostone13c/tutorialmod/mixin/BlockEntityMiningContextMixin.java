package net.twostone13c.tutorialmod.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DropExperienceEntityBlock;
import net.twostone13c.tutorialmod.enchantment.ExpDuplicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DropExperienceEntityBlock.class)
public abstract class BlockEntityMiningContextMixin {
	@WrapOperation(method = "spawnAfterBreak(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/item/ItemStack;ZLnet/minecraft/world/entity/Entity;)V",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/DropExperienceEntityBlock;tryDropExperience(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/util/valueproviders/IntProvider;)V"))
	private void tutorialmod$trackMiningContext(DropExperienceEntityBlock block, ServerLevel serverLevel, BlockPos blockPos,
												ItemStack tool, IntProvider xpRange, Operation<Void> original, @Local(argsOnly = true) Entity source) {
		Player player = source instanceof Player miningPlayer ? miningPlayer : null;
		ExpDuplicator.withMiningContext(player, tool,
				() -> original.call(block, serverLevel, blockPos, tool, xpRange));
	}
}