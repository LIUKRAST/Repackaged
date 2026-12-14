package net.liukrast.repackaged.registry;

import net.minecraft.core.registries.Registries;
import com.simibubi.create.content.logistics.packager.PackagerRenderer;
import com.simibubi.create.content.logistics.packager.PackagerVisual;
import dev.engine_room.flywheel.lib.visualization.SimpleBlockEntityVisualizer;
import net.liukrast.repackaged.Repackaged;
import net.liukrast.repackaged.content.energy.BatteryChargerBlockEntity;
import net.liukrast.repackaged.content.fluid.FluidPackagerBlockEntity;
import net.liukrast.repackaged.content.logistics.PackageShelfBlockEntity;
import net.liukrast.repackaged.content.logistics.PackageShelfRenderer;
import net.liukrast.repackaged.content.logistics.PackagerConnectorBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

@SuppressWarnings("DataFlowIssue")
public class RepackagedBlockEntityTypes {
    private RepackagedBlockEntityTypes() {}

    private static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Repackaged.CONSTANTS.getModId());

    public static final RegistryObject<BlockEntityType<FluidPackagerBlockEntity>> FLUID_PACKAGER = REGISTER.register("fluid_packager", () -> BlockEntityType.Builder.of(FluidPackagerBlockEntity::new, RepackagedBlocks.FLUID_PACKAGER.get()).build(null));
    public static final RegistryObject<BlockEntityType<BatteryChargerBlockEntity>> BATTERY_CHARGER = REGISTER.register("battery_charger", () -> BlockEntityType.Builder.of(BatteryChargerBlockEntity::new, RepackagedBlocks.BATTERY_CHARGER.get()).build(null));
    public static final RegistryObject<BlockEntityType<PackageShelfBlockEntity>> PACKAGE_SHELF = REGISTER.register("package_shelf", () -> BlockEntityType.Builder.of(PackageShelfBlockEntity::new, RepackagedBlocks.PACKAGE_SHELF.get()).build(null));
    public static final RegistryObject<BlockEntityType<PackagerConnectorBlockEntity>> PACKAGER_CONNECTOR = REGISTER.register("packager_connector", () -> BlockEntityType.Builder.of(PackagerConnectorBlockEntity::new, RepackagedBlocks.PACKAGER_CONNECTOR.get()).build(null));

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }

    @OnlyIn(Dist.CLIENT)
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(FLUID_PACKAGER.get(), PackagerRenderer::new);
        event.registerBlockEntityRenderer(BATTERY_CHARGER.get(), PackagerRenderer::new);
        event.registerBlockEntityRenderer(PACKAGE_SHELF.get(), PackageShelfRenderer::new);
    }

    @OnlyIn(Dist.CLIENT)
    public static void fmlClientSetup(FMLClientSetupEvent ignored) {
        SimpleBlockEntityVisualizer.builder(FLUID_PACKAGER.get())
                .factory(PackagerVisual::new)
                .skipVanillaRender(be -> false)
                .apply();
        SimpleBlockEntityVisualizer.builder(BATTERY_CHARGER.get())
                .factory(PackagerVisual::new)
                .skipVanillaRender(be -> false)
                .apply();
        SimpleBlockEntityVisualizer.builder(PACKAGE_SHELF.get())
                .factory(PackagerVisual::new)
                .skipVanillaRender(be -> false)
                .apply();
    }
}
