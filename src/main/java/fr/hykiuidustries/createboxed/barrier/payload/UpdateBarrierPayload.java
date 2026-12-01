package fr.hykiuidustries.createboxed.barrier.payload;

import fr.hykiuidustries.createboxed.CreateBoxed;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jspecify.annotations.NullMarked;

import java.util.HashMap;
import java.util.Map;

@NullMarked
public record UpdateBarrierPayload(Map<Integer, Boolean> updatedSlot)
    implements CustomPacketPayload {

    public static final StreamCodec<ByteBuf, Map<Integer, Boolean>> CHANGES_CODEC =
        ByteBufCodecs.map(
            HashMap::new,
            ByteBufCodecs.VAR_INT,   // clé : l'index
            ByteBufCodecs.BOOL       // valeur : le nouvel état
        );

    public static final StreamCodec<ByteBuf, UpdateBarrierPayload> CODEC =
        CHANGES_CODEC.map(
            UpdateBarrierPayload::new,
            UpdateBarrierPayload::updatedSlot
        );
    public static final CustomPacketPayload.Type<InitBarrierPayload> TYPE = new CustomPacketPayload.Type<>(
        ResourceLocation.fromNamespaceAndPath(CreateBoxed.MOD_ID, "update_barrier"));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}