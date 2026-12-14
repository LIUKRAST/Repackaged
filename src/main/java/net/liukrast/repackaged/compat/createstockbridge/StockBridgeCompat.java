package net.liukrast.repackaged.compat.createstockbridge;

import com.tom.stockbridge.ae.AbstractAEStockBridgeBlockEntity;
import net.liukrast.compat.Compat;
import net.liukrast.repackaged.Repackaged;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Compat("createstockbridge")
public class StockBridgeCompat {
    private static final ResourceLocation CAPABILITY_ID = Repackaged.CONSTANTS.id("stock_bridge");

    public StockBridgeCompat(IEventBus bus) {
        MinecraftForge.EVENT_BUS.addGenericListener(BlockEntity.class, StockBridgeCompat::attachCapabilities);
    }

    private static void attachCapabilities(AttachCapabilitiesEvent<BlockEntity> event) {
        if(!(event.getObject() instanceof AbstractAEStockBridgeBlockEntity bridge)) return;
        Provider provider = new Provider(bridge);
        event.addCapability(CAPABILITY_ID, provider);
        event.addListener(provider::invalidate);
    }

    private static final class Provider implements ICapabilityProvider {
        private final LazyOptional<IFluidHandler> fluid;
        private final LazyOptional<IEnergyStorage> energy;

        private Provider(AbstractAEStockBridgeBlockEntity bridge) {
            fluid = LazyOptional.of(() -> new BridgeFluidHandler(bridge));
            energy = ModList.get().isLoaded("appflux") ? AppliedFluxCapability.create(bridge) : LazyOptional.empty();
        }

        @Override
        public <T> @NotNull LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
            if(cap == ForgeCapabilities.FLUID_HANDLER) return fluid.cast();
            if(cap == ForgeCapabilities.ENERGY) return energy.cast();
            return LazyOptional.empty();
        }

        private void invalidate() {
            fluid.invalidate();
            energy.invalidate();
        }
    }

    private static final class AppliedFluxCapability {
        static LazyOptional<IEnergyStorage> create(AbstractAEStockBridgeBlockEntity bridge) {
            return LazyOptional.of(() -> new BridgeEnergyStorage(bridge));
        }
    }
}
