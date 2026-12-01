package fr.hykiuidustries.createboxed.barrier.client;

import fr.hykiuidustries.createboxed.barrier.payload.InitBarrierPayload;
import fr.hykiuidustries.createboxed.barrier.payload.UpdateBarrierPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class ClientBarrierPayloadHandler {
    public static void handleChanges(UpdateBarrierPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> ClientBarrierData.applyChanges(payload));
    }

    public static void handleInit(InitBarrierPayload payload, IPayloadContext ctx) {

    }
}
