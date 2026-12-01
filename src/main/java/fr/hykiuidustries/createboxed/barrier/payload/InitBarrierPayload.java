package fr.hykiuidustries.createboxed.barrier.payload;

import fr.hykiuidustries.createboxed.CreateBoxed;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jspecify.annotations.NullMarked;

import java.util.BitSet;

@NullMarked
public record InitBarrierPayload(
    BitSet unlockedSlot,
    Integer plot
) implements CustomPacketPayload {

    public static final StreamCodec<ByteBuf, BitSet> BITSET_CODEC = StreamCodec.of(
        (buf, bits) -> new FriendlyByteBuf(buf).writeBitSet(bits),
        buf -> new FriendlyByteBuf(buf).readBitSet()
    );


    public static final StreamCodec<ByteBuf, InitBarrierPayload> CODEC = StreamCodec.composite(
        BITSET_CODEC,
        InitBarrierPayload::unlockedSlot,
        ByteBufCodecs.INT,
        InitBarrierPayload::plot,
        InitBarrierPayload::new
    );

    public static final CustomPacketPayload.Type<InitBarrierPayload> TYPE = new CustomPacketPayload.Type<>(
        ResourceLocation.fromNamespaceAndPath(CreateBoxed.MOD_ID, "barrier"));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
