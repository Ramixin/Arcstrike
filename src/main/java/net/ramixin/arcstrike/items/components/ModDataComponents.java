package net.ramixin.arcstrike.items.components;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.ramixin.arcstrike.Arcstrike;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ModDataComponents {

    public static final Supplier<DataComponentType<VolleyId>> VOLLEY_ID = register("volley_id", (b) -> b.persistent(VolleyId.CODEC).networkSynchronized(VolleyId.STREAM_CODEC));

    private static <T> Supplier<DataComponentType<T>> register(String path, final UnaryOperator<DataComponentType.Builder<T>> builder) {
        return Arcstrike.medium().register(BuiltInRegistries.DATA_COMPONENT_TYPE, Arcstrike.id(path), () -> builder.apply(DataComponentType.builder()).build());
    }

    public static void onInitialize() {

    }

}
