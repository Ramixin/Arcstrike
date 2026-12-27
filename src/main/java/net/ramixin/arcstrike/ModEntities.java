package net.ramixin.arcstrike;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.ramixin.arcstrike.dagger.DaggerProjectile;

import java.util.function.Supplier;

public class ModEntities {

    private static final EntityType.Builder<DaggerProjectile> daggerBuilder = EntityType.Builder.of(DaggerProjectile::new, MobCategory.MISC);
    public static final Supplier<EntityType<DaggerProjectile>> DAGGER = register("dagger", daggerBuilder
            .updateInterval(20).clientTrackingRange(4).sized(0.5F, 0.5F).noLootTable());
    public static final ModelLayerLocation DAGGER_MODEL = new ModelLayerLocation(Arcstrike.id("dagger"), "main");

    private static <T extends Entity> Supplier<EntityType<T>> register(String path, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Arcstrike.id(path));
        return Arcstrike.medium().register(BuiltInRegistries.ENTITY_TYPE, key.identifier(), () -> builder.build(key));
    }

    public static void onInitialize() {

    }

}
