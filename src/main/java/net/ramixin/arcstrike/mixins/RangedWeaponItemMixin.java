package net.ramixin.arcstrike.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.item.ItemStack;
import net.minecraft.item.RangedWeaponItem;
import net.ramixin.arcstrike.util.ModExtraResources;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;


@Mixin(RangedWeaponItem.class)
public class RangedWeaponItemMixin {

    @ModifyReturnValue(method = "method_18816",at = @At("RETURN"))
    private static boolean addDaggersToPredicate(boolean original, @Local(argsOnly = true) ItemStack stack) {
        if(!stack.isIn(ModExtraResources.DAGGERS)) return original;
        if(stack.getMaxDamage() - stack.getDamage() <= 2) return original;
        return true;
    }

}
