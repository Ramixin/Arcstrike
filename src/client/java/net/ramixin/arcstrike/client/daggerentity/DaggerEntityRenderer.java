package net.ramixin.arcstrike.client.daggerentity;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.ramixin.arcstrike.Arcstrike;
import net.ramixin.arcstrike.DaggerEntity;
import net.ramixin.arcstrike.client.ArcstrikeClient;
import net.ramixin.arcstrike.items.DaggerItem;

public class DaggerEntityRenderer extends EntityRenderer<DaggerEntity, DaggerEntityRenderState> {

    private final DaggerEntityModel model;

    public DaggerEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        model = new DaggerEntityModel(context.getPart(ArcstrikeClient.DAGGER_LAYER));
    }

    @Override
    public DaggerEntityRenderState createRenderState() {
        return new DaggerEntityRenderState();
    }

    @Override
    public void render(DaggerEntityRenderState state, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(state.yaw-90));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(state.pitch+90));
        matrices.translate(0.1, -0.6, -0.04);
        VertexConsumer vertexConsumer = ItemRenderer.getItemGlintConsumer(vertexConsumers, this.model.getLayer(getTexture(state)), false, false);
        this.model.render(matrices, vertexConsumer, light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
        super.render(state, matrices, vertexConsumers, light);
    }

    @Override
    public void updateRenderState(DaggerEntity entity, DaggerEntityRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
        state.yaw = entity.getYaw();
        state.pitch = entity.getPitch();
        state.daggerItem = DaggerItem.DaggerType.fromString(entity.getDaggerType());
    }

    public Identifier getTexture(DaggerEntityRenderState state) {
        if (state.daggerItem == null) return Arcstrike.id("");
        return Arcstrike.id("textures/entity/dagger/"+state.daggerItem.asString()+"_dagger.png");
    }
}
