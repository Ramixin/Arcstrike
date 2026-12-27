package net.ramixin.arcstrike.items.components;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

public record VolleyId(UUID uuid) {

    public static final Codec<VolleyId> CODEC = UUIDUtil.CODEC.xmap(VolleyId::new, VolleyId::uuid);

    public static final StreamCodec<ByteBuf, VolleyId> STREAM_CODEC = UUIDUtil.STREAM_CODEC.map(VolleyId::new, VolleyId::uuid);

    public static VolleyId get(ItemStack stack) {
        VolleyId id = stack.get(ModDataComponents.VOLLEY_ID.get());
        if(id != null) return id;
        VolleyId newId = new VolleyId(UUID.randomUUID());
        stack.set(ModDataComponents.VOLLEY_ID.get(), newId);
        return newId;
    }

}
