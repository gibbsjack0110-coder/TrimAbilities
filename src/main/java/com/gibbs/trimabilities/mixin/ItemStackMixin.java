package com.gibbs.trimabilities.mixin;

import com.gibbs.trimabilities.TrimConfig;
import com.gibbs.trimabilities.TrimHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public class ItemStackMixin {

    @Inject(method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V",
            at = @At("HEAD"), cancellable = true)
    private void saveDurability(int amount, ServerLevel level, ServerPlayer player, Consumer<Item> onBreak, CallbackInfo ci) {
       if (player != null && TrimConfig.INSTANCE.isEnabled("diamond") && TrimHelper.hasTrim(player, TrimMaterials.DIAMOND)) {
            if (level.getRandom().nextFloat() < TrimConfig.INSTANCE.diamondSaveChance) {
                ci.cancel();
            }
        }
    }
}