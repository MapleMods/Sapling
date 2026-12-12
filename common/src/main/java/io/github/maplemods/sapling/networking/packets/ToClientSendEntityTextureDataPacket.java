package io.github.maplemods.sapling.networking.packets;

import io.github.maplemods.sapling.commonnetwork.networking.data.PacketContext;
import io.github.maplemods.sapling.commonnetwork.networking.data.Side;
import io.github.maplemods.sapling.data.ClientVariables;
import io.github.maplemods.sapling.data.Constants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

public class ToClientSendEntityTextureDataPacket implements CustomPacketPayload {
    public static final Identifier CHANNEL = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "to_client_send_entity_texture_data_packet");

    public static final CustomPacketPayload.Type<ToClientSendEntityTextureDataPacket> TYPE =
            new CustomPacketPayload.Type<>(CHANNEL);

    public static final StreamCodec<FriendlyByteBuf, ToClientSendEntityTextureDataPacket> STREAM_CODEC =
            StreamCodec.ofMember(ToClientSendEntityTextureDataPacket::encode, ToClientSendEntityTextureDataPacket::new);

    private final UUID entityUUID;
    private final Identifier textureIdentifier;

    public ToClientSendEntityTextureDataPacket(FriendlyByteBuf buf) {
        this.entityUUID = buf.readUUID();
        this.textureIdentifier = buf.readIdentifier();
    }

    public ToClientSendEntityTextureDataPacket(UUID entityUUID, Identifier textureIdentifier) {
        this.entityUUID = entityUUID;
        this.textureIdentifier = textureIdentifier;
    }

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeUUID(entityUUID);
        buf.writeIdentifier(textureIdentifier);
    }

    public static void handle(PacketContext<ToClientSendEntityTextureDataPacket> ctx) {
        if (ctx.side().equals(Side.CLIENT)) {
            ToClientSendEntityTextureDataPacket packet = ctx.message();

            UUID entityUUID = packet.entityUUID;
            Identifier textureIdentifier = packet.textureIdentifier;

            if (entityUUID == null || textureIdentifier == null) {
                return;
            }

            ClientVariables.cachedTextures.put(entityUUID, textureIdentifier);
        }
    }
}