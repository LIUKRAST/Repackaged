package net.liukrast.repackaged.registry;

import net.liukrast.deployer.lib.logistics.board.PanelType;
import net.liukrast.deployer.lib.registry.DeployerRegistries;
import net.liukrast.repackaged.Repackaged;
import net.liukrast.repackaged.content.energy.EnergyPanelBehaviour;
import net.liukrast.repackaged.content.fluid.FluidPanelBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class RepackagedPanels {
    private RepackagedPanels() {}
    private static final DeferredRegister<PanelType<?>> REGISTER = DeferredRegister.create(DeployerRegistries.PANEL_KEY, Repackaged.CONSTANTS.getModId());

    public static final RegistryObject<PanelType<FluidPanelBehaviour>> FLUID = REGISTER.register("fluid", () -> new PanelType<>(FluidPanelBehaviour::new, FluidPanelBehaviour.class));
    public static final RegistryObject<PanelType<EnergyPanelBehaviour>> ENERGY = REGISTER.register("energy", () -> new PanelType<>(EnergyPanelBehaviour::new, EnergyPanelBehaviour.class));

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
