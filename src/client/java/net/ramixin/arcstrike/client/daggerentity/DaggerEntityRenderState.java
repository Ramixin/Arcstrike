package net.ramixin.arcstrike.client.daggerentity;

import net.minecraft.client.render.entity.state.EntityRenderState;
import net.ramixin.arcstrike.items.DaggerItem;

public class DaggerEntityRenderState extends EntityRenderState {

    public float pitch;
    public float yaw;
    public DaggerItem.DaggerType daggerItem;

    public DaggerEntityRenderState() {}
}
