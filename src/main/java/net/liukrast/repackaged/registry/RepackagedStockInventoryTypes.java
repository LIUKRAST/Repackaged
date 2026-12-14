package net.liukrast.repackaged.registry;

import net.liukrast.deployer.lib.logistics.packager.StockInventoryType;
import net.liukrast.deployer.lib.registry.DeployerRegistries;
import net.liukrast.repackaged.Repackaged;
import net.liukrast.repackaged.content.energy.Energy;
import net.liukrast.repackaged.content.energy.EnergyStack;
import net.liukrast.repackaged.content.energy.EnergyStockInventoryType;
import net.liukrast.repackaged.content.fluid.FluidStockInventoryType;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class RepackagedStockInventoryTypes {
    private RepackagedStockInventoryTypes() {}

    private static final DeferredRegister<StockInventoryType<?,?,?>> REGISTER = DeferredRegister.create(DeployerRegistries.STOCK_INVENTORY_KEY, Repackaged.CONSTANTS.getModId());

    public static final RegistryObject<StockInventoryType<Fluid, FluidStack, IFluidHandler>> FLUID = REGISTER.register("fluid", FluidStockInventoryType::new);
    public static final RegistryObject<StockInventoryType<Energy, EnergyStack, IEnergyStorage>> ENERGY = REGISTER.register("energy", EnergyStockInventoryType::new);

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
