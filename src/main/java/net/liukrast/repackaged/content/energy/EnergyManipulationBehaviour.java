package net.liukrast.repackaged.content.energy;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import com.simibubi.create.foundation.blockEntity.behaviour.inventory.CapManipulationBehaviourBase;
import net.minecraft.core.Direction;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class EnergyManipulationBehaviour extends CapManipulationBehaviourBase<IEnergyStorage, EnergyManipulationBehaviour> {
    public static final BehaviourType<EnergyManipulationBehaviour> OBSERVE = new BehaviourType<>();
    private final BehaviourType<EnergyManipulationBehaviour> behaviourType;
    private Supplier<IEnergyStorage> fallback;

    public EnergyManipulationBehaviour(SmartBlockEntity be, InterfaceProvider target) {
        this(OBSERVE, be, target);
    }

    private EnergyManipulationBehaviour(BehaviourType<EnergyManipulationBehaviour> type, SmartBlockEntity be, InterfaceProvider target) {
        super(be, target);
        this.behaviourType = type;
    }

    public EnergyManipulationBehaviour withFallback(Supplier<IEnergyStorage> fallback) {
        this.fallback = fallback;
        return this;
    }

    public boolean hasExternalInventory() {
        return super.getInventory() != null;
    }

    @Override
    public boolean hasInventory() {
        return getInventory() != null;
    }

    @Override
    public @Nullable IEnergyStorage getInventory() {
        IEnergyStorage external = super.getInventory();
        if (external != null || fallback == null)
            return external;
        return fallback.get();
    }

    @Override
    protected BlockCapability<IEnergyStorage, Direction> capability() {
        return Capabilities.EnergyStorage.BLOCK;
    }

    @Override
    public BehaviourType<?> getType() {
        return behaviourType;
    }
}
