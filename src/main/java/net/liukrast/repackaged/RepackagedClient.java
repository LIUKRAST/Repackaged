package net.liukrast.repackaged;

import net.liukrast.repackaged.content.module.RepackagedModule;
import net.createmod.ponder.foundation.PonderIndex;
import net.liukrast.deployer.lib.helper.ClientRegisterHelpers;
import net.liukrast.repackaged.content.energy.EnergyGaugeSlot;
import net.liukrast.repackaged.content.energy.EnergyRequesterTabScreen;
import net.liukrast.repackaged.content.energy.EnergyTabScreen;
import net.liukrast.repackaged.content.fluid.*;
import net.liukrast.repackaged.content.logistics.PackageShelfBehaviour;
import net.liukrast.repackaged.registry.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fluids.FluidStack;

public class RepackagedClient {
    private RepackagedClient() {}

    static void init(IEventBus eventBus) {
        eventBus.addListener(RepackagedBlockEntityTypes::registerRenderers);
        eventBus.addListener(RepackagedBlockEntityTypes::fmlClientSetup);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, RepackagedConfig.Client.SPEC);
        RepackagedPartialModels.init();
        eventBus.addListener(RepackagedClient::fMLClientSetup);
        MinecraftForge.EVENT_BUS.addListener(RepackagedClient::onTick);
    }

    private static void onTick(TickEvent.ClientTickEvent event) {
        PackageShelfBehaviour.tick();
    }

    private static void fMLClientSetup(FMLClientSetupEvent event) {
        ClientRegisterHelpers.registerPackageVisual4ChainConveyor(BottleChainVisual::new);
        ClientRegisterHelpers.registerPackageVisual4Entity(BottleVisual::new,
                box -> {
                    if(RepackagedItems.STANDARD_BOTTLES.stream().noneMatch(def -> box.box.is(def.get()))) return false;
                    var fluid = RepackagedDataComponentTypes.BOTTLE_CONTENTS.getOrDefault(box.box, FluidStack.EMPTY);
                    return !fluid.isEmpty();
                });
        if(RepackagedModule.FLUID.isEnabled()) {
            ClientRegisterHelpers.registerStockKeeperTab(FluidTabScreen::new);
            ClientRegisterHelpers.registerRedstoneRequesterTab(RepackagedStockInventoryTypes.FLUID.get(), FluidRequesterTabScreen::new);
        }
        if(RepackagedModule.ENERGY.isEnabled()) {
            ClientRegisterHelpers.registerStockKeeperTab(EnergyTabScreen::new);
            ClientRegisterHelpers.registerRedstoneRequesterTab(RepackagedStockInventoryTypes.ENERGY.get(), EnergyRequesterTabScreen::new);
        }
        ClientRegisterHelpers.registerGaugeSlot(RepackagedPanels.FLUID.get(), FluidGaugeSlot::new);
        ClientRegisterHelpers.registerGaugeSlot(RepackagedPanels.ENERGY.get(), EnergyGaugeSlot::new);

        PonderIndex.addPlugin(new RepackagedPonderPlugin());
    }
}
