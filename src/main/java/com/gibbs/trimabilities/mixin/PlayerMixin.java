package com.gibbs.trimabilities.mixin;

import com.gibbs.trimabilities.TrimHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Player.class)
public class PlayerMixin {

    @ModifyVariable(method = "giveExperiencePoints", at = @At("HEAD"), argsOnly = true)
    private int boostXp(int points) {
        Player self = (Player) (Object) this;
        if (points > 0 && TrimHelper.hasTrim(self, TrimMaterials.LAPIS)) {
            return Math.round(points * 1.15f);
        }
        return points;
    }
}
