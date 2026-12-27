package net.ramixin.arcstrike.dagger;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.ramixin.arcstrike.ModEntities;
import org.jspecify.annotations.NonNull;

public class DaggerRenderer extends EntityRenderer<DaggerProjectile, DaggerRenderState> {

    private final DaggerModel model;

    public DaggerRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new DaggerModel(context.bakeLayer(ModEntities.DAGGER_MODEL));
    }

    @Override
    public @NonNull DaggerRenderState createRenderState() {
        return new DaggerRenderState();
    }

    @Override
    public void submit(DaggerRenderState state, PoseStack poseStack, @NonNull SubmitNodeCollector submitNodeCollector, @NonNull CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.rotateDegrees(Axis.YP, state.yRot - 90.0F);
        poseStack.rotateDegrees(Axis.ZP, state.xRot + 90.0F);

        Identifier texture = getTexture(state.itemId);
        if (state.hasGlint)
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.entitySolidGlint(texture), state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        else
            submitNodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, texture, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);

        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    @Override
    public void extractRenderState(@NonNull DaggerProjectile entity, @NonNull DaggerRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.hasGlint = entity.hasGlint();
        state.yRot = entity.getYRot(partialTicks);
        state.xRot = entity.getXRot(partialTicks);
        state.itemId = BuiltInRegistries.ITEM.getKey(entity.getDaggerStack().getItem());
    }

    private static Identifier getTexture(Identifier itemId) {
        return itemId.withPrefix("textures/entity/dagger/").withSuffix(".png");
    }
}
