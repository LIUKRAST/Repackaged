package net.liukrast.repackaged.content.energy;

import net.liukrast.repackaged.RepackagedConfig;
import net.neoforged.neoforge.energy.IEnergyStorage;

public class ChargerEnergyBuffer implements IEnergyStorage {
    private final Runnable onChanged;
    private int energy;

    public ChargerEnergyBuffer(Runnable onChanged) {
        this.onChanged = onChanged;
    }

    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        int received = Math.max(0, Math.min(toReceive, getMaxEnergyStored() - energy));
        if (!simulate && received > 0) {
            energy += received;
            onChanged.run();
        }
        return received;
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        int extracted = Math.max(0, Math.min(toExtract, energy));
        if (!simulate && extracted > 0) {
            energy -= extracted;
            onChanged.run();
        }
        return extracted;
    }

    @Override
    public int getEnergyStored() {
        return energy;
    }

    @Override
    public int getMaxEnergyStored() {
        return RepackagedConfig.Server.BATTERY_CHARGER_BUFFER.getAsInt();
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public boolean canReceive() {
        return true;
    }

    public void setEnergy(int energy) {
        this.energy = Math.max(0, energy);
    }
}
