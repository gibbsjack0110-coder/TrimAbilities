package com.gibbs.trimabilities;

import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimMaterial;

import java.util.HashSet;
import java.util.Set;

public class TrimHelper {

    private static final EquipmentSlot[] ARMOR_SLOTS = {
        EquipmentSlot.HEAD,
        EquipmentSlot.CHEST,
        EquipmentSlot.LEGS,
        EquipmentSlot.FEET
    };

    public static Set<ResourceKey<TrimMaterial>> getTrims(LivingEntity entity) {
        Set<ResourceKey<TrimMaterial>> trims = new HashSet<>();

        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = entity.getItemBySlot(slot);
            ArmorTrim trim = stack.get(DataComponents.TRIM);
            if (trim != null) {
                trim.material().unwrapKey().ifPresent(trims::add);
            }
        }
        return trims;
    }

    public static boolean hasTrim(LivingEntity entity, ResourceKey<TrimMaterial> material) {
        return getTrims(entity).contains(material);
    }
}