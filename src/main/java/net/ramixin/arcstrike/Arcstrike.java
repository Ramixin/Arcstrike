package net.ramixin.arcstrike;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.ramixin.arcstrike.commonapi.LoaderMedium;
import net.ramixin.arcstrike.dagger.DaggerProjectile;
import net.ramixin.arcstrike.dagger.DaggerRenderer;
import net.ramixin.arcstrike.dagger.DaggerSelect;
import net.ramixin.arcstrike.items.ModItems;
import net.ramixin.arcstrike.items.components.ModDataComponents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Arcstrike {

    public static final CrossbowItem.ChargeType ARCSTRIKE_DAGGER = CrossbowItem.ChargeType.valueOf("ARCSTRIKE_DAGGER");

    public static final String MODID = "arcstrike";
    public static final String MOD_NAME = "Arcstrike";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static final Identifier DAGGER_ID = Arcstrike.id("dagger");

    private static final List<Identifier> daggerRegistry = new ArrayList<>();
    private static LoaderMedium medium;

    public static void onInitialize(LoaderMedium medium) {
        LOGGER.info("Initializing (1/1)");
        Arcstrike.medium = medium;
        ModItems.onInitialize();
        bootstrapDaggers();

        ModMixson.onInitialize();
        if(medium.isClient())
            ModClientMixson.onInitialize();

        ModEntities.onInitialize();

        medium.register(BuiltInClientRegistries.ENTITY_RENDERER, DAGGER_ID, () -> (EntityRendererProvider<DaggerProjectile>) DaggerRenderer::new);
        medium.register(BuiltInClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, DAGGER_ID, () -> DaggerSelect.TYPE);

        ModEnchantments.onInitialize();
        ModDataComponents.onInitialize();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    public static LoaderMedium medium() {
        if(medium == null) throw new IllegalStateException("Arcstrike loader medium not initialized");
        return medium;
    }

    @SafeVarargs
    public static void registerDagger(ResourceKey<Item>... itemId) {
        for(ResourceKey<Item> id : itemId)
            daggerRegistry.add(id.identifier());
    }

    public static Collection<Identifier> viewDaggerEntries() {
        return Collections.unmodifiableCollection(daggerRegistry);
    }

    public static Identifier getDaggerId(Item item) {
        Identifier itemId = BuiltInRegistries.ITEM.getKey(item);
        if(!daggerRegistry.contains(itemId)) return null;
        else return itemId;
    }

    private static void bootstrapDaggers() {
        registerDagger(
                ModItems.Ids.WOODEN_DAGGER,
                ModItems.Ids.STONE_DAGGER,
                ModItems.Ids.COPPER_DAGGER,
                ModItems.Ids.IRON_DAGGER,
                ModItems.Ids.GOLDEN_DAGGER,
                ModItems.Ids.DIAMOND_DAGGER,
                ModItems.Ids.NETHERITE_DAGGER
        );
    }

}
