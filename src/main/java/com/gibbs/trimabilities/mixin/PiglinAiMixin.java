package com.gibbs.trimabilities.mixin;

import com.gibbs.trimabilities.TrimConfig;
import com.gibbs.trimabilities.TrimHelper;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PiglinAi.class)
public class PiglinAiMixin {

   @Inject(method = "isWearingSafeArmor", at = @At("HEAD"), cancellable = true)
    private static void checkGoldTrim(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (TrimConfig.INSTANCE.isEnabled("gold") && TrimHelper.hasTrim(entity, TrimMaterials.GOLD)) {
            cir.setReturnValue(true);
        }
    }
}
        