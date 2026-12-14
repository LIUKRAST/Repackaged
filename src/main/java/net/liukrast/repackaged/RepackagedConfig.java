package net.liukrast.repackaged;

import net.neoforged.neoforge.common.ModConfigSpec;

public class RepackagedConfig {
    private RepackagedConfig() {}

    public static class Client {
        private Client() {}
        private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

        public static final ModConfigSpec.BooleanValue PACKAGE_GOGGLE_INFO = BUILDER
                .comment("Adds a simple goggle overlay on package entities")
                .define("packageGoggleInformation", true);

        static final ModConfigSpec SPEC = BUILDER.build();
    }

    public static class Startup {
        private Startup() {}
        private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

        public static final ModConfigSpec.BooleanValue FLUID_MODULE = BUILDER
                .comment("Enables fluid logistics: Fluid Packager, Fluid Gauge, bottles and the fluid tabs of Stock Keepers and Redstone Requesters")
                .comment("When disabled, its items are hidden and cannot be crafted. They are still registered, so worlds that use them keep them")
                .comment("REQUIRES RESTART!")
                .define("fluidModule", true);

        public static final ModConfigSpec.BooleanValue ENERGY_MODULE = BUILDER
                .comment("Enables energy logistics: Battery Charger, Energy Gauge, batteries and the energy tabs of Stock Keepers and Redstone Requesters")
                .comment("When disabled, its items are hidden and cannot be crafted. They are still registered, so worlds that use them keep them")
                .comment("REQUIRES RESTART!")
                .define("energyModule", true);

        static final ModConfigSpec SPEC = BUILDER.build();
    }

    public static class Server {
        private Server() {}
        private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
        public static final ModConfigSpec.BooleanValue VANILLA_CRAFTER_UNPACKING = BUILDER
                .comment("Makes so vanilla crafters respect order context from packaging requests")
                .define("vanillaCrafterUnpacking", true);

        public static final ModConfigSpec.BooleanValue BOX_ORDER_FIX = BUILDER
                .comment("Makes so boxes always unpack in the correct order, even without passing through a re-packager")
                .define("boxOrderFix", true);

        public static final ModConfigSpec.IntValue MAX_BATTERY_ENERGY = BUILDER
                .comment("Defines the max amount of energy a battery can contain")
                .comment("REQUIRES RESTART!")
                .defineInRange("maxBatteryEnergy", 500_000, 1, Integer.MAX_VALUE);

        public static final ModConfigSpec.IntValue BATTERY_LIGHTNING_SPAWN = BUILDER
                .comment("Defines at what amount of energy a battery will spawn a lightning when opened directly by a player")
                .defineInRange("batteryLightningSpawn", 100_000, 1, Integer.MAX_VALUE);

        public static final ModConfigSpec.IntValue BOTTLE_CAPACITY = BUILDER
                .comment("Defines how much fluid a bottle can contain")
                .comment("REQUIRES RESTART!")
                .defineInRange("bottleCapacity", 1000, 1, Integer.MAX_VALUE);

        public static final ModConfigSpec.IntValue BATTERY_CHARGER_BUFFER = BUILDER
                .comment("Defines how much energy a battery charger can buffer. The buffer takes energy pushed into the charger and is used after the energy storage behind it")
                .defineInRange("batteryChargerBuffer", 500_000, 1, Integer.MAX_VALUE);

        static final ModConfigSpec SPEC = BUILDER.build();
    }
}
