package net.ramixin.arcstrike.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.select.Charge;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.ramixin.arcstrike.Arcstrike;
import net.ramixin.arcstrike.items.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Charge.class)
public class ChargeMixin {

    @Inject(method = "get(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/world/entity/LivingEntity;ILnet/minecraft/world/item/ItemDisplayContext;)Lnet/minecraft/world/item/CrossbowItem$ChargeType;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/component/ChargedProjectiles;isEmpty()Z"), cancellable = true)
    public void setToDaggerIfLoaded(ItemStack itemStack, ClientLevel level, LivingEntity owner, int seed, ItemDisplayContext displayContext, CallbackInfoReturnable<CrossbowItem.ChargeType> cir, @Local(name = "projectiles") ChargedProjectiles projectiles) {
        if(projectiles.isEmpty()) return;
        ItemStackTemplate stack = projectiles.items().getFirst();
        if(!stack.is(ModItems.DAGGER_TAG)) return;
        cir.setReturnValue(Arcstrike.ARCSTRIKE_DAGGER);
    }

}
