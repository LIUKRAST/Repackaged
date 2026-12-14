package net.liukrast.repackaged;

import net.liukrast.deployer.lib.component.DataComponentType;
import com.simibubi.create.api.contraption.BlockMovementChecks;
import net.liukrast.deployer.lib.helper.Constants;
import net.liukrast.repackaged.content.logistics.PackageShelfBlock;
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
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.liukrast.repackaged.content.module.ModuleEnabledCondition;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Mod("repackaged")
public class Repackaged {
    public static final Constants CONSTANTS = Constants.of("repackaged");

    public Repackaged() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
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
        CraftingHelper.register(ModuleEnabledCondition.Serializer.INSTANCE);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, RepackagedConfig.Startup.SPEC);
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, RepackagedConfig.Server.SPEC);
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> RepackagedClient.init(eventBus));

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
        generator.addProvider(event.includeServer(), new RepackagedRecipeProvider(packOutput));
        generator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(
                        new LootTableProvider.SubProviderEntry(RepackagedBlockLootSubProvider::new, LootContextParamSets.BLOCK)
                )));
        //generator.addProvider(event.includeServer(), )
    }
}
