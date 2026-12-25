package com.gibbs.trimabilities.mixin;

import com.gibbs.trimabilities.TrimConfig;
import com.gibbs.trimabilities.TrimHelper;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Villager.class)
public class VillagerMixin {

    @Inject(method = "updateSpecialPrices", at = @At("TAIL"))
    private void applyEmeraldDiscount(Player player, CallbackInfo ci) {
       if (!TrimConfig.INSTANCE.isEnabled("emerald") || !TrimHelper.hasTrim(player, TrimMaterials.EMERALD)) return;

        Villager self = (Villager) (Object) this;
        for (MerchantOffer offer : self.getOffers()) {
            int basePrice = offer.getBaseCostA().getCount();
            int discount = Math.max(1, Math.round(basePrice * 0.10f));
            offer.addToSpecialPriceDiff(-discount);
        }
    }
}