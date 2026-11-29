package net.liukrast.repackaged.content.energy;

import net.neoforged.neoforge.energy.IEnergyStorage;

public record CombinedEnergyStorage(IEnergyStorage external, IEnergyStorage buffer) implements IEnergyStorage {

    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        int received = external.canReceive() ? external.receiveEnergy(toReceive, simulate) : 0;
        return received + buffer.receiveEnergy(toReceive - received, simulate);
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        int extracted = external.canExtract() ? external.extractEnergy(toExtract, simulate) : 0;
        return extracted + buffer.extractEnergy(toExtract - extracted, simulate);
    }

    @Override
    public int getEnergyStored() {
        int externalStored = external.canExtract() ? external.extractEnergy(external.getEnergyStored(), true) : 0;
        return saturatedAdd(externalStored, buffer.getEnergyStored());
    }

    @Override
    public int getMaxEnergyStored() {
        return saturatedAdd(external.getMaxEnergyStored(), buffer.getMaxEnergyStored());
    }

    @Override
    public boolean canExtract() {
        return external.canExtract() || buffer.canExtract();
    }

    @Override
    public boolean canReceive() {
        return external.canReceive() || buffer.canReceive();
    }

    private static int saturatedAdd(int a, int b) {
        long sum = (long) a + b;
        return sum > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) sum;
    }
}
