package net.liukrast.repackaged.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.liukrast.repackaged.content.module.RepackagedModule;
import net.liukrast.deployer.lib.helper.MinecraftHelpers;
import net.liukrast.deployer.lib.logistics.packager.GenericPackageItem;
import net.liukrast.repackaged.Repackaged;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;

public class RepackagedCreativeModeTabs {
    private RepackagedCreativeModeTabs() {}

    private static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Repackaged.CONSTANTS.getModId());

    static {
        REGISTER.register("main_tab", () -> MinecraftHelpers.CreativeTabs.createMainTab(Repackaged.CONSTANTS.getModId(), new ItemStack(RepackagedItems.STANDARD_BOTTLES.get(0).get()))
                .displayItems((pars, out) -> {
                    for(var entry : RepackagedBlocks.ITEMS.getEntries()) {
                        if(RepackagedModule.isHidden(entry.get())) continue;
                        out.accept(entry.get());
                    }
                    for(var entry : RepackagedItems.REGISTER.getEntries()) {
                        if(entry.get() instanceof GenericPackageItem gpi && gpi.style.rare()) continue;
                        if(RepackagedModule.isHidden(entry.get())) continue;
                        out.accept(entry.get());
                    }
                    Repackaged.CONSTANTS.getElements(BuiltInRegistries.FLUID).forEach(f -> out.accept(f.getBucket()));
                })
                .build());
    }

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
