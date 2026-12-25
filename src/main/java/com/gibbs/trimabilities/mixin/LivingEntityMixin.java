package com.gibbs.trimabilities.mixin;

import com.gibbs.trimabilities.TrimConfig;
import com.gibbs.trimabilities.TrimHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @ModifyVariable(method = "knockback", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private double reduceKnockback(double strength) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (TrimConfig.INSTANCE.isEnabled("iron") && TrimHelper.hasTrim(self, TrimMaterials.IRON)) {
            return strength * TrimConfig.INSTANCE.ironKnockbackMultiplier;
        }
        return strength;
    }

    @Inject(method = "hurtServer", at = @At("HEAD"), cancellable = true)
    private void blockLightning(ServerLevel level, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (TrimConfig.INSTANCE.isEnabled("copper") && source.is(DamageTypes.LIGHTNING_BOLT) && TrimHelper.hasTrim(self, TrimMaterials.COPPER)) {
            cir.setReturnValue(false);
        }
    }

    @ModifyVariable(method = "hurtServer", at = @At("HEAD"), argsOnly = true)
    private float reduceFireDamage(float amount, ServerLevel level, DamageSource source) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (TrimConfig.INSTANCE.isEnabled("quartz") && source.is(DamageTypeTags.IS_FIRE) && TrimHelper.hasTrim(self, TrimMaterials.QUARTZ)) {
            return amount * TrimConfig.INSTANCE.quartzFireDamageMultiplier;
        }
        return amount;
    }

    @ModifyVariable(method = "hurtServer", at = @At("HEAD"), argsOnly = true)
    private float reduceFallDamage(float amount, ServerLevel level, DamageSource source) {
        LivingEntity self = (LivingEntity) (Object) this;
       if (TrimConfig.INSTANCE.isEnabled("resin") && source.is(DamageTypes.FALL) && TrimHelper.hasTrim(self, TrimMaterials.RESIN)) {
            return amount * TrimConfig.INSTANCE.resinFallDamageMultiplier;
        }
        return amount;
    }
}