package net.liukrast.repackaged.registry;

import net.liukrast.deployer.lib.network.codec.StreamCodecs;
import net.liukrast.deployer.lib.component.DataComponentRegister;
import com.mojang.serialization.Codec;
import net.liukrast.deployer.lib.logistics.GenericPackageOrderData;
import net.liukrast.deployer.lib.logistics.stockTicker.GenericOrderContained;
import net.liukrast.repackaged.Repackaged;
import net.liukrast.repackaged.content.energy.EnergyStack;
import net.liukrast.deployer.lib.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.liukrast.deployer.lib.network.codec.ByteBufCodecs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.DeferredRegister;

import static net.liukrast.deployer.lib.helper.MinecraftHelpers.DataComponents.createContext;
import static net.liukrast.deployer.lib.helper.MinecraftHelpers.DataComponents.createOrderData;

public class RepackagedDataComponentTypes {
    private RepackagedDataComponentTypes() {}

    public static final DataComponentRegister REGISTER = DataComponentRegister.create(Repackaged.CONSTANTS.getModId());

    public static final DataComponentType<FluidStack> BOTTLE_CONTENTS = REGISTER.register("bottle_contents", () -> DataComponentType.<FluidStack>builder()
            .persistent(FluidStack.CODEC)
            .networkSynchronized(StreamCodecs.OPTIONAL_FLUID_STACK)
            .build());

    public static final DataComponentType<GenericPackageOrderData<FluidStack>> BOTTLE_ORDER_DATA = REGISTER.register("bottle_order_data", () -> createOrderData(RepackagedStockInventoryTypes.FLUID::get).build());

    public static final DataComponentType<GenericOrderContained<FluidStack>> BOTTLE_ORDER_CONTEXT = REGISTER.register("bottle_order_context", () -> createContext(RepackagedStockInventoryTypes.FLUID::get).build());

    public static final DataComponentType<Integer> BATTERY_CONTENTS = REGISTER.register("battery_contents", () -> DataComponentType.<Integer>builder()
            .persistent(Codec.INT)
            .networkSynchronized(ByteBufCodecs.INT)
            .build());

    public static final DataComponentType<GenericPackageOrderData<EnergyStack>> BATTERY_ORDER_DATA = REGISTER.register("battery_order_data", () -> createOrderData(RepackagedStockInventoryTypes.ENERGY::get).build());

    public static final DataComponentType<GenericOrderContained<EnergyStack>> BATTERY_ORDER_CONTEXT = REGISTER.register("battery_order_context", () -> createContext(RepackagedStockInventoryTypes.ENERGY::get).build());

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
