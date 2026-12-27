package net.ramixin.arcstrike.dagger;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.ramixin.arcstrike.Arcstrike;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public record DaggerSelect() implements SelectItemModelProperty<Identifier> {

    public static final Type<DaggerSelect, Identifier> TYPE = Type.create(MapCodec.unit(new DaggerSelect()), Identifier.CODEC);

    @Override
    public @Nullable Identifier get(@NonNull ItemStack itemStack, @Nullable ClientLevel level, @Nullable LivingEntity owner, int seed, @NonNull ItemDisplayContext displayContext) {
        ChargedProjectiles projectiles = itemStack.get(DataComponents.CHARGED_PROJECTILES);
        if(projectiles == null) return null;
        ItemStackTemplate stack = projectiles.items().getFirst();
        return Arcstrike.getDaggerId(stack.item().value());
    }

    @Override
    public @NonNull Codec<Identifier> valueCodec() {
        return Identifier.CODEC;
    }

    @Override
    public @NonNull Type<? extends SelectItemModelProperty<Identifier>, Identifier> type() {
        return TYPE;
    }
}
