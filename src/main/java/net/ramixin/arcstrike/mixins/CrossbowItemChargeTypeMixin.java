package net.ramixin.arcstrike.mixins;

import net.minecraft.world.item.CrossbowItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(CrossbowItem.ChargeType.class)
public enum CrossbowItemChargeTypeMixin {
    ARCSTRIKE_DAGGER("arcstrike:dagger");

    @Shadow
    CrossbowItemChargeTypeMixin(String name) {}
}
