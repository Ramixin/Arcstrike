package net.ramixin.arcstrike.dagger;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;

public class DaggerRenderState extends EntityRenderState {
    public float xRot;
    public float yRot;
    public boolean hasGlint;
    public Identifier itemId;
}
