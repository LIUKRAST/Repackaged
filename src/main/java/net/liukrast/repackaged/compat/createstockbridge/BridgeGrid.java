package net.liukrast.repackaged.compat.createstockbridge;

import appeng.api.config.Actionable;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.storage.StorageHelper;
import appeng.me.helpers.MachineSource;
import com.tom.stockbridge.ae.AbstractAEStockBridgeBlockEntity;
import org.jetbrains.annotations.Nullable;

final class BridgeGrid {
    private final AbstractAEStockBridgeBlockEntity bridge;
    private final IActionSource source;

    BridgeGrid(AbstractAEStockBridgeBlockEntity bridge) {
        this.bridge = bridge;
        this.source = new MachineSource(bridge);
    }

    @Nullable
    IGrid grid() {
        if (bridge.getLevel() == null || bridge.getLevel().isClientSide() || bridge.behaviour.redstonePower == 15)
            return null;
        return bridge.getMainNode().getGrid();
    }

    long stored(AEKey key) {
        IGrid grid = grid();
        return grid == null ? 0 : grid.getStorageService().getCachedInventory().get(key);
    }

    long extract(AEKey key, long amount, boolean simulate) {
        IGrid grid = grid();
        if (grid == null || amount <= 0)
            return 0;
        return StorageHelper.poweredExtraction(grid.getEnergyService(), grid.getStorageService().getInventory(), key, amount, source, simulate ? Actionable.SIMULATE : Actionable.MODULATE);
    }

    long insert(AEKey key, long amount, boolean simulate) {
        IGrid grid = grid();
        if (grid == null || amount <= 0)
            return 0;
        return StorageHelper.poweredInsert(grid.getEnergyService(), grid.getStorageService().getInventory(), key, amount, source, simulate ? Actionable.SIMULATE : Actionable.MODULATE);
    }

    static int clamp(long value) {
        return (int) Math.min(Integer.MAX_VALUE, Math.max(0, value));
    }
}
