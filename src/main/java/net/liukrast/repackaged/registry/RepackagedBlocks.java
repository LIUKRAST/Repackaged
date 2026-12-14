package net.liukrast.repackaged.registry;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import com.simibubi.create.foundation.data.SharedProperties;
import net.liukrast.deployer.lib.logistics.packager.SimplePackagerBlock;
import net.liukrast.repackaged.Repackaged;
import net.liukrast.repackaged.content.logistics.PackageShelfBlock;
import net.liukrast.repackaged.content.logistics.PackagerConnectorBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import java.util.Optional;

public class RepackagedBlocks {
    private RepackagedBlocks() {}

    private static final DeferredRegister<Block> REGISTER = DeferredRegister.create(ForgeRegistries.BLOCKS, Repackaged.CONSTANTS.getModId());
    protected static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Repackaged.CONSTANTS.getModId());

    public static final RegistryObject<SimplePackagerBlock> FLUID_PACKAGER = REGISTER.register("fluid_packager", () -> new SimplePackagerBlock(BlockBehaviour.Properties.copy(SharedProperties.softMetal())
            .noOcclusion()
            .isRedstoneConductor(($1, $2, $3) -> false)
            .mapColor(MapColor.TERRACOTTA_ORANGE)
            .sound(SoundType.COPPER),
            RepackagedBlockEntityTypes.FLUID_PACKAGER::get,
            ForgeCapabilities.FLUID_HANDLER,
            Optional.of(RepackagedPartialModels.FLUID_PACKAGER_TRAY)
    ));
    public static final RegistryObject<SimplePackagerBlock> BATTERY_CHARGER = REGISTER.register("battery_charger", () -> new SimplePackagerBlock(BlockBehaviour.Properties.copy(SharedProperties.softMetal())
            .noOcclusion()
            .isRedstoneConductor(($1, $2, $3) -> false)
            .mapColor(MapColor.TERRACOTTA_YELLOW)
            .sound(SoundType.AMETHYST),
            RepackagedBlockEntityTypes.BATTERY_CHARGER::get,
            ForgeCapabilities.ENERGY,
            Optional.of(RepackagedPartialModels.BATTERY_CHARGER_TRAY)
    ));

    public static final RegistryObject<PackageShelfBlock> PACKAGE_SHELF = REGISTER.register("package_shelf", () -> new PackageShelfBlock(BlockBehaviour.Properties.copy(SharedProperties.softMetal())
            .noOcclusion()
            .isRedstoneConductor(($1, $2, $3) -> false)
            .mapColor(MapColor.TERRACOTTA_BLUE)
            .sound(SoundType.NETHERITE_BLOCK)
    ));

    public static final RegistryObject<PackagerConnectorBlock> PACKAGER_CONNECTOR = REGISTER.register("packager_connector", () -> new PackagerConnectorBlock(BlockBehaviour.Properties.copy(SharedProperties.softMetal())
            .noOcclusion()
            .isRedstoneConductor(($1, $2, $3) -> false)
            .mapColor(MapColor.TERRACOTTA_BLUE)
            .sound(SoundType.NETHERITE_BLOCK)
    ));

    static {
        ITEMS.register("fluid_packager", () -> new BlockItem(FLUID_PACKAGER.get(), new Item.Properties()));
        ITEMS.register("battery_charger", () -> new BlockItem(BATTERY_CHARGER.get(), new Item.Properties()));
        ITEMS.register("package_shelf", () -> Repackaged.CONSTANTS.wrapWithShiftSummary(new BlockItem(PACKAGE_SHELF.get(), new Item.Properties())));
        ITEMS.register("packager_connector", () -> new BlockItem(PACKAGER_CONNECTOR.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
        ITEMS.register(eventBus);
    }

}
