package net.ramixin.arcstrike.client.daggerentity;

import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayer;

public class DaggerEntityModel extends Model {

    public DaggerEntityModel(ModelPart root) {
        super(root, RenderLayer::getEntitySolid);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("bone", ModelPartBuilder.create().uv(0, 14).cuboid(-5.3125F, 3.4063F, -0.5F, 3.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(13, 3).cuboid(-7.3125F, 4.4063F, -0.5F, 3.0F, 3.0F, 1.0F, new Dilation(0.0F))
                .uv(13, 8).cuboid(-4.3125F, 2.4063F, -0.5F, 4.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 17).cuboid(-0.3125F, 2.4063F, -0.5F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F))
                .uv(18, 14).cuboid(-4.3125F, 4.4063F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-3.3125F, -0.5938F, -0.5F, 4.0F, 3.0F, 1.0F, new Dilation(0.0F))
                .uv(7, 17).cuboid(-4.3125F, -1.5938F, -0.5F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(7, 20).cuboid(-4.3125F, -0.5938F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 5).cuboid(-1.3125F, -1.5938F, -0.5F, 5.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 8).cuboid(-0.3125F, -2.5938F, -0.5F, 5.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 11).cuboid(0.6875F, -3.5938F, -0.5F, 5.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(11, 0).cuboid(1.6875F, -4.5938F, -0.5F, 5.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(13, 11).cuboid(2.6875F, -5.5937F, -0.5F, 4.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(9, 14).cuboid(3.6875F, -6.5937F, -0.5F, 3.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(14, 17).cuboid(0.6875F, -0.5938F, -0.5F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(12, 20).cuboid(0.6875F, 0.4063F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0446F, 13.1382F, 0.5F, -1.5708F, 0.7418F, -1.5708F));
        return TexturedModelData.of(modelData, 32, 32);
    }

}
