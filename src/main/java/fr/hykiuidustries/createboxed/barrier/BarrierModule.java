package fr.hykiuidustries.createboxed.barrier;

import fr.hykiuidustries.createboxed.barrier.client.ClientBarrierPayloadHandler;
import fr.hykiuidustries.createboxed.barrier.payload.InitBarrierPayload;
import fr.hykiuidustries.createboxed.modules.Module;
import fr.hykiuidustries.createboxed.modules.ModuleContext;
import fr.hykiuidustries.createboxed.plot.PlotManager;
import fr.hykiuidustries.createboxed.plot.PlotModule;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

import java.util.Set;

public class BarrierModule implements Module {
    public static final String ID = "barrier";

    @MonotonicNonNull
    private BarrierManager manager;

    public void registerPayload(PayloadRegistrar registrar) {
        registrar.playToClient(
            InitBarrierPayload.TYPE,
            InitBarrierPayload.CODEC,
            ClientBarrierPayloadHandler::handleInit
        );
        registrar.playToClient(
            InitBarrierPayload.TYPE,
            InitBarrierPayload.CODEC,
            ClientBarrierPayloadHandler::handleInit
        );
    }

    @Override
    public Set<String> dependencies() {
        return Set.of(PlotModule.ID);
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void enable(ModuleContext ctx) {
        var plotManager = ctx.services().require(PlotManager.class);
        manager = new BarrierManager(plotManager);
        ctx.services().register(manager);
    }
}
