package net.liukrast.repackaged.compat.createstockbridge;

import com.glodblock.github.appflux.common.me.key.FluxKey;
import com.glodblock.github.appflux.common.me.key.type.EnergyType;
import com.tom.stockbridge.ae.AbstractAEStockBridgeBlockEntity;
import net.neoforged.neoforge.energy.IEnergyStorage;

public class BridgeEnergyStorage implements IEnergyStorage {
    private static final FluxKey FE = FluxKey.of(EnergyType.FE);
    private final BridgeGrid grid;

    public BridgeEnergyStorage(AbstractAEStockBridgeBlockEntity bridge) {
        this.grid = new BridgeGrid(bridge);
    }

    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        return BridgeGrid.clamp(grid.insert(FE, toReceive, simulate));
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        return BridgeGrid.clamp(grid.extract(FE, toExtract, simulate));
    }

    @Override
    public int getEnergyStored() {
        return BridgeGrid.clamp(grid.stored(FE));
    }

    @Override
    public int getMaxEnergyStored() {
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public boolean canReceive() {
        return true;
    }
}
