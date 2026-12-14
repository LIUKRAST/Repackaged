package net.liukrast.repackaged.content.module;

import com.mojang.serialization.Codec;
import net.liukrast.repackaged.RepackagedConfig;
import net.liukrast.repackaged.registry.RepackagedBlocks;
import net.liukrast.repackaged.registry.RepackagedItems;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.function.Supplier;
import java.util.stream.Stream;

public enum RepackagedModule implements StringRepresentable {
    FLUID("fluid", () -> RepackagedConfig.Startup.FLUID_MODULE),
    ENERGY("energy", () -> RepackagedConfig.Startup.ENERGY_MODULE);

    public static final Codec<RepackagedModule> CODEC = StringRepresentable.fromEnum(RepackagedModule::values);

    private final String name;
    private final Supplier<ModConfigSpec.BooleanValue> config;

    RepackagedModule(String name, Supplier<ModConfigSpec.BooleanValue> config) {
        this.name = name;
        this.config = config;
    }

    public boolean isEnabled() {
        return config.get().getAsBoolean();
    }

    public Stream<? extends ItemLike> items() {
        return switch (this) {
            case FLUID -> Stream.concat(
                    Stream.of(RepackagedBlocks.FLUID_PACKAGER, RepackagedItems.FLUID_GAUGE),
                    RepackagedItems.bottleStream());
            case ENERGY -> Stream.concat(
                    Stream.of(RepackagedBlocks.BATTERY_CHARGER, RepackagedItems.ENERGY_GAUGE),
                    Stream.concat(RepackagedItems.STANDARD_BATTERIES.stream(), RepackagedItems.RARE_BATTERIES.stream()));
        };
    }

    public static @Nullable RepackagedModule of(Item item) {
        return Arrays.stream(values())
                .filter(module -> module.items().anyMatch(like -> like.asItem() == item))
                .findFirst()
                .orElse(null);
    }

    public static boolean isHidden(Item item) {
        RepackagedModule module = of(item);
        return module != null && !module.isEnabled();
    }

    @Override
    public @NotNull String getSerializedName() {
        return name;
    }
}
