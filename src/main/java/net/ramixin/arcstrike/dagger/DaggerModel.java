package net.ramixin.arcstrike.dagger;

import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Unit;
import org.joml.Math;

public class DaggerModel extends Model<Unit> {

    public DaggerModel(ModelPart root) {
        super(root, RenderTypes::entitySolid);
    }


    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 14).addBox(-5.3125F, 3.4063F, -0.5F, 3.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(13, 3).addBox(-7.3125F, 4.4063F, -0.5F, 3.0F, 3.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(13, 8).addBox(-4.3125F, 2.4063F, -0.5F, 4.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(0, 17).addBox(-0.3125F, 2.4063F, -0.5F, 2.0F, 2.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(18, 14).addBox(-4.3125F, 4.4063F, -0.5F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(0, 0).addBox(-3.3125F, -0.5938F, -0.5F, 4.0F, 3.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(7, 17).addBox(-4.3125F, -1.5938F, -0.5F, 2.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(7, 20).addBox(-4.3125F, -0.5938F, -0.5F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(0, 5).addBox(-1.3125F, -1.5938F, -0.5F, 5.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(0, 8).addBox(-0.3125F, -2.5938F, -0.5F, 5.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(0, 11).addBox(0.6875F, -3.5938F, -0.5F, 5.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(11, 0).addBox(1.6875F, -4.5938F, -0.5F, 5.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(13, 11).addBox(2.6875F, -5.5937F, -0.5F, 4.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(9, 14).addBox(3.6875F, -6.5937F, -0.5F, 3.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(14, 17).addBox(0.6875F, -0.5938F, -0.5F, 2.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(12, 20).addBox(0.6875F, 0.4063F, -0.5F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE), PartPose.offsetAndRotation(0.0446F, 4f, 0.5F, 0, 0, Math.toRadians(-47)));
        return LayerDefinition.create(mesh, 32, 32);
    }
}
