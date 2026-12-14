package net.liukrast.repackaged;

import com.simibubi.create.api.contraption.BlockMovementChecks;
import com.simibubi.create.api.packager.unpacking.UnpackingHandler;
import net.liukrast.deployer.lib.helper.Constants;
import net.liukrast.repackaged.content.logistics.PackageShelfBlock;
import net.liukrast.repackaged.content.logistics.VanillaCrafterUnpackingHandler;
import net.liukrast.repackaged.datagen.*;
import net.liukrast.repackaged.datagen.loot.RepackagedBlockLootSubProvider;
import net.liukrast.repackaged.datagen.tags.RepackagedBlockTagsProvider;
import net.liukrast.repackaged.datagen.tags.RepackagedItemTagsProvider;
import net.liukrast.repackaged.registry.*;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.energy.ComponentEnergyStorage;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@Mod("repackaged")
public class Repackaged {
    public static final Constants CONSTANTS = Constants.of("repackaged");

    public Repackaged(IEventBus eventBus, ModContainer container) {
        RepackagedBlockEntityTypes.register(eventBus);
        RepackagedBlocks.register(eventBus);
        RepackagedDataComponentTypes.register(eventBus);
        RepackagedItems.register(eventBus);
        RepackagedStockInventoryTypes.register(eventBus);
        eventBus.register(this);
        RepackagedPackageStyles.init();
        RepackagedCreativeModeTabs.register(eventBus);
        RepackagedPanels.register(eventBus);
        RepackagedArmInteractionPointTypes.register(eventBus);
        RepackagedConditionCodecs.register(eventBus);

        container.registerConfig(ModConfig.Type.STARTUP, RepackagedConfig.Startup.SPEC);
        container.registerConfig(ModConfig.Type.SERVER, RepackagedConfig.Server.SPEC);

        BlockMovementChecks.registerAttachedCheck((state, level, pos, dir) -> {
            var block = RepackagedBlocks.PACKAGE_SHELF.get();
            if(!state.is(block)) return BlockMovementChecks.CheckResult.PASS;
            var state1 = level.getBlockState(pos.relative(dir));
            if(!state1.is(block)) return BlockMovementChecks.CheckResult.PASS;
            if(dir == Direction.DOWN && state1.getValue(PackageShelfBlock.TYPE) != PackageShelfBlock.Type.TOP)
                return BlockMovementChecks.CheckResult.SUCCESS;
            if(dir == Direction.UP && state1.getValue(PackageShelfBlock.TYPE) != PackageShelfBlock.Type.BOTTOM)
                return BlockMovementChecks.CheckResult.SUCCESS;
            return BlockMovementChecks.CheckResult.PASS;
        });


        //noinspection UnstableApiUsage
        UnpackingHandler.REGISTRY.register(Blocks.CRAFTER, VanillaCrafterUnpackingHandler.INSTANCE);
    }

    @SubscribeEvent
    public void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                RepackagedBlockEntityTypes.FLUID_PACKAGER.get(),
                (be, context) -> be.inventory
        );

        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                RepackagedBlockEntityTypes.BATTERY_CHARGER.get(),
                (be, context) -> be.inventory
        );

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                RepackagedBlockEntityTypes.BATTERY_CHARGER.get(),
                (be, context) -> be.getExternalInput()
        );

        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (stack, $) -> new ComponentEnergyStorage(stack, RepackagedDataComponentTypes.BATTERY_CONTENTS.get(), RepackagedConfig.Server.MAX_BATTERY_ENERGY.getAsInt(), RepackagedConfig.Server.MAX_BATTERY_ENERGY.getAsInt(), RepackagedConfig.Server.MAX_BATTERY_ENERGY.getAsInt()),
                Stream.concat(RepackagedItems.RARE_BATTERIES.stream(), RepackagedItems.STANDARD_BATTERIES.stream()).toArray(DeferredItem[]::new)
        );

        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                RepackagedBlockEntityTypes.PACKAGE_SHELF.get(),
                (be, context) -> be.inventory
        );
    }

    @SubscribeEvent
    public void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        generator.addProvider(event.includeClient(), new RepackagedLanguageProvider(packOutput));
        generator.addProvider(event.includeClient(), new RepackagedBlockModelProvider(packOutput, helper));
        generator.addProvider(event.includeClient(), new RepackagedItemModelProvider(packOutput, helper));
        generator.addProvider(event.includeClient(), new RepackagedBlockStateProvider(packOutput, helper));
        var blockTagProvider = new RepackagedBlockTagsProvider(packOutput, lookupProvider, helper);
        generator.addProvider(event.includeServer(), blockTagProvider);
        generator.addProvider(event.includeServer(), new RepackagedItemTagsProvider(packOutput, lookupProvider, blockTagProvider.contentsGetter(), helper));
        generator.addProvider(event.includeServer(), new RepackagedRecipeProvider(packOutput, lookupProvider));
        var dataPackProvider = new RepackagedDatapackBuiltinEntriesProvider(packOutput, lookupProvider);
        generator.addProvider(event.includeServer(), dataPackProvider);
        generator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(
                        new LootTableProvider.SubProviderEntry(RepackagedBlockLootSubProvider::new, LootContextParamSets.BLOCK)
                ), lookupProvider));
        //generator.addProvider(event.includeServer(), )
    }
}
