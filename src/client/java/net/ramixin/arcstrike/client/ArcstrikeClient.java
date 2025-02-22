package net.ramixin.arcstrike.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.ramixin.arcstrike.Arcstrike;
import net.ramixin.arcstrike.DaggerEntity;
import net.ramixin.arcstrike.client.daggerentity.DaggerEntityModel;
import net.ramixin.arcstrike.client.daggerentity.DaggerEntityRenderer;

public class ArcstrikeClient implements ClientModInitializer {

    public static final EntityModelLayer DAGGER_LAYER = new EntityModelLayer(Arcstrike.id("dagger"), "main");

    @Override
    public void onInitializeClient() {

        EntityRendererRegistry.register(DaggerEntity.DAGGER_ENTITY_TYPE, DaggerEntityRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(DAGGER_LAYER, DaggerEntityModel::getTexturedModelData);

    }
}
