package net.twostone13c.tutorialmod.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.player.Player;
import net.twostone13c.tutorialmod.item.custom.SpectreStaffItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class SpectreVexAllianceMixin {
	@Inject(method = "isAlliedTo(Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
	private void tutorialmod$alliedSpectreVexWithPlayers(Entity other, CallbackInfoReturnable<Boolean> cir) {
		Entity entity = (Entity) (Object) this;
		if (entity instanceof Vex && entity.entityTags().contains(SpectreStaffItem.SPECTRE_VEX_TAG)
				&& other instanceof Player) {
			cir.setReturnValue(true);
		}
	}
}