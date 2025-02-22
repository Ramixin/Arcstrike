package net.ramixin.arcstrike.client.mixins;

import net.minecraft.client.render.item.property.select.SelectProperties;
import net.minecraft.client.render.item.property.select.SelectProperty;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import net.ramixin.arcstrike.Arcstrike;
import net.ramixin.arcstrike.client.DaggerTypeProperty;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SelectProperties.class)
public class SelectPropertiesMixin {

    @Shadow @Final public static Codecs.IdMapper<Identifier, SelectProperty.Type<?, ?>> ID_MAPPER;

    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void insertDaggerTypeSelector(CallbackInfo ci) {
        ID_MAPPER.put(Arcstrike.id("dagger_type"), DaggerTypeProperty.TYPE);
    }

}
