package net.liukrast.repackaged;

import net.minecraftforge.common.ForgeConfigSpec;

public class RepackagedConfig {
    private RepackagedConfig() {}

    public static class Client {
        private Client() {}
        private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

        public static final ForgeConfigSpec.BooleanValue PACKAGE_GOGGLE_INFO = BUILDER
                .comment("Adds a simple goggle overlay on package entities")
                .define("packageGoggleInformation", true);

        static final ForgeConfigSpec SPEC = BUILDER.build();
    }

    public static class Startup {
        private Startup() {}
        private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

        public static final ForgeConfigSpec.BooleanValue FLUID_MODULE = BUILDER
                .comment("Enables fluid logistics: Fluid Packager, Fluid Gauge, bottles and the fluid tabs of Stock Keepers and Redstone Requesters")
                .comment("When disabled, its items are hidden and cannot be crafted. They are still registered, so worlds that use them keep them")
                .comment("REQUIRES RESTART!")
                .define("fluidModule", true);

        public static final ForgeConfigSpec.BooleanValue ENERGY_MODULE = BUILDER
                .comment("Enables energy logistics: Battery Charger, Energy Gauge, batteries and the energy tabs of Stock Keepers and Redstone Requesters")
                .comment("When disabled, its items are hidden and cannot be crafted. They are still registered, so worlds that use them keep them")
                .comment("REQUIRES RESTART!")
                .define("energyModule", true);

        static final ForgeConfigSpec SPEC = BUILDER.build();
    }

    public static class Server {
        private Server() {}
        private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
        public static final ForgeConfigSpec.BooleanValue BOX_ORDER_FIX = BUILDER
                .comment("Makes so boxes always unpack in the correct order, even without passing through a re-packager")
                .define("boxOrderFix", true);

        public static final ForgeConfigSpec.IntValue MAX_BATTERY_ENERGY = BUILDER
                .comment("Defines the max amount of energy a battery can contain")
                .comment("REQUIRES RESTART!")
                .defineInRange("maxBatteryEnergy", 500_000, 1, Integer.MAX_VALUE);

        public static final ForgeConfigSpec.IntValue BATTERY_LIGHTNING_SPAWN = BUILDER
                .comment("Defines at what amount of energy a battery will spawn a lightning when opened directly by a player")
                .defineInRange("batteryLightningSpawn", 100_000, 1, Integer.MAX_VALUE);

        public static final ForgeConfigSpec.IntValue BOTTLE_CAPACITY = BUILDER
                .comment("Defines how much fluid a bottle can contain")
                .comment("REQUIRES RESTART!")
                .defineInRange("bottleCapacity", 1000, 1, Integer.MAX_VALUE);

        public static final ForgeConfigSpec.IntValue BATTERY_CHARGER_BUFFER = BUILDER
                .comment("Defines how much energy a battery charger can buffer. The buffer takes energy pushed into the charger and is used after the energy storage behind it")
                .defineInRange("batteryChargerBuffer", 500_000, 1, Integer.MAX_VALUE);

        static final ForgeConfigSpec SPEC = BUILDER.build();
    }
}
