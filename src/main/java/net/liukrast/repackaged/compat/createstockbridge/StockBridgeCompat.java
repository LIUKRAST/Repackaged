package net.liukrast.repackaged.compat.createstockbridge;

import com.tom.stockbridge.ae.AERegistration;
import net.liukrast.compat.Compat;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@Compat("createstockbridge")
public class StockBridgeCompat {
    public StockBridgeCompat(IEventBus bus) {
        bus.addListener(StockBridgeCompat::registerCapabilities);
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, AERegistration.BRIDGE_TILE.get(), (be, side) -> new BridgeFluidHandler(be));
        if (ModList.get().isLoaded("appflux"))
            AppliedFluxCapability.register(event);
    }

    private static final class AppliedFluxCapability {
        static void register(RegisterCapabilitiesEvent event) {
            event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, AERegistration.BRIDGE_TILE.get(), (be, side) -> new BridgeEnergyStorage(be));
        }
    }
}
