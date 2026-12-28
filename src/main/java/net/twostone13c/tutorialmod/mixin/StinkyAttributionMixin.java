package net.twostone13c.tutorialmod.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.twostone13c.tutorialmod.effect.ModEffects;
import net.twostone13c.tutorialmod.effect.StinkyAttribution;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class StinkyAttributionMixin {
	@Inject(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z", at = @At("RETURN"))
	private void tutorialmod$captureStinkyApplier(MobEffectInstance effect, @Nullable Entity source,
												  CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValueZ() && effect.is(ModEffects.STINKY)) {
			LivingEntity entity = (LivingEntity) (Object) this;
			if (entity.level() instanceof ServerLevel) {
				StinkyAttribution.capture(entity, source);
			}
		}
	}
}