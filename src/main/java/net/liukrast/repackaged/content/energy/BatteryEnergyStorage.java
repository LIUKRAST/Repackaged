package net.liukrast.repackaged.content.energy;

import net.liukrast.repackaged.RepackagedConfig;
import net.liukrast.repackaged.registry.RepackagedDataComponentTypes;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BatteryEnergyStorage implements IEnergyStorage, ICapabilityProvider {
    private final ItemStack stack;
    private final LazyOptional<IEnergyStorage> holder = LazyOptional.of(() -> this);

    public BatteryEnergyStorage(ItemStack stack) {
        this.stack = stack;
    }

    private int capacity() {
        return RepackagedConfig.Server.MAX_BATTERY_ENERGY.get();
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        if(stack.getCount() != 1) return 0;
        int stored = getEnergyStored();
        int received = Math.max(0, Math.min(capacity() - stored, maxReceive));
        if(!simulate && received > 0) RepackagedDataComponentTypes.BATTERY_CONTENTS.set(stack, stored + received);
        return received;
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        if(stack.getCount() != 1) return 0;
        int stored = getEnergyStored();
        int extracted = Math.max(0, Math.min(stored, maxExtract));
        if(!simulate && extracted > 0) RepackagedDataComponentTypes.BATTERY_CONTENTS.set(stack, stored - extracted);
        return extracted;
    }

    @Override
    public int getEnergyStored() {
        return Math.min(RepackagedDataComponentTypes.BATTERY_CONTENTS.getOrDefault(stack, 0), capacity());
    }

    @Override
    public int getMaxEnergyStored() {
        return capacity();
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public boolean canReceive() {
        return true;
    }

    @Override
    public <T> @NotNull LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return ForgeCapabilities.ENERGY.orEmpty(cap, holder);
    }
}
