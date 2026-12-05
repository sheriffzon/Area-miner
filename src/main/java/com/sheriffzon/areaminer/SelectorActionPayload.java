package com.sheriffzon.areaminer;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** Small client-to-server request; the server validates every action. */
public record SelectorActionPayload(int action) implements CustomPacketPayload {
    public static final Type<SelectorActionPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AreaMiner.MOD_ID, "selector_action"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SelectorActionPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, SelectorActionPayload::action, SelectorActionPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
