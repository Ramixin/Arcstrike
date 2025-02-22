package net.ramixin.arcstrike.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.render.item.property.select.SelectProperty;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ModelTransformationMode;
import net.ramixin.arcstrike.items.DaggerItem;
import org.jetbrains.annotations.Nullable;

public record DaggerTypeProperty() implements SelectProperty<DaggerItem.DaggerType> {

    public static final SelectProperty.Type<DaggerTypeProperty, DaggerItem.DaggerType> TYPE = Type.create(MapCodec.unit(new DaggerTypeProperty()), DaggerItem.DaggerType.CODEC);

    @Override
    public DaggerItem.DaggerType getValue(ItemStack stack, @Nullable ClientWorld world, @Nullable LivingEntity user, int seed, ModelTransformationMode modelTransformationMode) {
        ChargedProjectilesComponent chargedProjectilesComponent = stack.get(DataComponentTypes.CHARGED_PROJECTILES);
        if (chargedProjectilesComponent == null || chargedProjectilesComponent.isEmpty()) return DaggerItem.DaggerType.IRON;
        ItemStack itemStack = chargedProjectilesComponent.getProjectiles().getFirst();
        if(itemStack.getItem() instanceof DaggerItem dagger) return dagger.getType();
        return DaggerItem.DaggerType.IRON;
    }

    @Override
    public Type<? extends SelectProperty<DaggerItem.DaggerType>, DaggerItem.DaggerType> getType() {
        return TYPE;
    }
}
