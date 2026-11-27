package net.liukrast.repackaged.compat.createstockbridge;

import appeng.api.networking.IGrid;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKey;
import com.tom.stockbridge.ae.AbstractAEStockBridgeBlockEntity;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class BridgeFluidHandler implements IFluidHandler {
    private final AbstractAEStockBridgeBlockEntity bridge;
    private final BridgeGrid grid;
    private List<FluidStack> snapshot = List.of();
    private long snapshotTick = Long.MIN_VALUE;

    public BridgeFluidHandler(AbstractAEStockBridgeBlockEntity bridge) {
        this.bridge = bridge;
        this.grid = new BridgeGrid(bridge);
    }

    private List<FluidStack> fluids() {
        long tick = bridge.getLevel() == null ? 0 : bridge.getLevel().getGameTime();
        if (tick == snapshotTick)
            return snapshot;
        snapshotTick = tick;
        IGrid network = grid.grid();
        if (network == null)
            return snapshot = List.of();
        List<FluidStack> fluids = new ArrayList<>();
        for (var entry : network.getStorageService().getCachedInventory()) {
            AEKey key = entry.getKey();
            if (key instanceof AEFluidKey fluidKey && entry.getLongValue() > 0)
                fluids.add(fluidKey.toStack(BridgeGrid.clamp(entry.getLongValue())));
        }
        return snapshot = fluids;
    }

    private void invalidate() {
        snapshotTick = Long.MIN_VALUE;
    }

    @Override
    public int getTanks() {
        return fluids().size();
    }

    @Override
    public @NotNull FluidStack getFluidInTank(int tank) {
        List<FluidStack> fluids = fluids();
        return tank < 0 || tank >= fluids.size() ? FluidStack.EMPTY : fluids.get(tank);
    }

    @Override
    public int getTankCapacity(int tank) {
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
        return true;
    }

    @Override
    public int fill(@NotNull FluidStack resource, @NotNull FluidAction action) {
        if (resource.isEmpty())
            return 0;
        int filled = BridgeGrid.clamp(grid.insert(AEFluidKey.of(resource), resource.getAmount(), action.simulate()));
        if (filled > 0 && action.execute())
            invalidate();
        return filled;
    }

    @Override
    public @NotNull FluidStack drain(@NotNull FluidStack resource, @NotNull FluidAction action) {
        if (resource.isEmpty())
            return FluidStack.EMPTY;
        int drained = BridgeGrid.clamp(grid.extract(AEFluidKey.of(resource), resource.getAmount(), action.simulate()));
        if (drained <= 0)
            return FluidStack.EMPTY;
        if (action.execute())
            invalidate();
        return resource.copyWithAmount(drained);
    }

    @Override
    public @NotNull FluidStack drain(int maxDrain, @NotNull FluidAction action) {
        List<FluidStack> fluids = fluids();
        if (fluids.isEmpty() || maxDrain <= 0)
            return FluidStack.EMPTY;
        return drain(fluids.getFirst().copyWithAmount(maxDrain), action);
    }
}
