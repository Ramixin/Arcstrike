package net.ramixin.arcstrike.client.mixins;

import com.chocohead.mm.api.ClassTinkerers;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.render.item.property.select.ChargeTypeProperty;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ModelTransformationMode;
import net.ramixin.arcstrike.util.ModExtraResources;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChargeTypeProperty.class)
public class ChargeTypePropertyMixin {

    @Inject(method = "getValue(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/world/ClientWorld;Lnet/minecraft/entity/LivingEntity;ILnet/minecraft/item/ModelTransformationMode;)Lnet/minecraft/item/CrossbowItem$ChargeType;", at = @At(value = "INVOKE", target = "Lnet/minecraft/component/type/ChargedProjectilesComponent;contains(Lnet/minecraft/item/Item;)Z"), cancellable = true)
    private void showDaggerCrossbowModelWhenDaggerIsLoaded(ItemStack itemStack, ClientWorld clientWorld, LivingEntity livingEntity, int i, ModelTransformationMode modelTransformationMode, CallbackInfoReturnable<CrossbowItem.ChargeType> cir, @Local ChargedProjectilesComponent component) {
        if (component.getProjectiles().getFirst().isIn(ModExtraResources.DAGGERS)) cir.setReturnValue(ClassTinkerers.getEnum(CrossbowItem.ChargeType.class, "DAGGER"));
    }

}
