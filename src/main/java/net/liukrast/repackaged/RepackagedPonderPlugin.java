package net.liukrast.repackaged;

import net.minecraft.core.registries.Registries;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.infrastructure.ponder.AllCreatePonderTags;
import net.createmod.ponder.api.registration.PonderPlugin;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.liukrast.deployer.lib.helper.ponder.SmartPonderRegistrationHelper;
import net.liukrast.repackaged.ponder.BatteryChargerPonder;
import net.liukrast.repackaged.ponder.PackageShelfPonder;
import net.liukrast.repackaged.ponder.PackagerConnectorPonder;
import net.liukrast.repackaged.ponder.StackedPackagersPonder;
import net.liukrast.repackaged.registry.RepackagedBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.system.NonnullDefault;

@NonnullDefault
public class RepackagedPonderPlugin implements PonderPlugin {
    @Override
    public String getModId() {
        return Repackaged.CONSTANTS.getModId();
    }

    @Override
    public void registerScenes(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        var HELPER = SmartPonderRegistrationHelper.of(helper.withKeyFunction(BuiltInRegistries.ITEM::getKey));
        var stacked = new StackedPackagersPonder();
        HELPER.forComponents(RepackagedBlocks.BATTERY_CHARGER.get().asItem())
                .addPonder(new BatteryChargerPonder())
                .addPonder(stacked);
        HELPER.forComponents(RepackagedBlocks.FLUID_PACKAGER.get().asItem(), AllBlocks.PACKAGER.get().asItem())
                .addPonder(stacked);
        HELPER.forComponents(RepackagedBlocks.PACKAGE_SHELF.get().asItem())
                .addPonder(new PackageShelfPonder());
        HELPER.forComponents(RepackagedBlocks.PACKAGER_CONNECTOR.get().asItem())
                .addPonder(new PackagerConnectorPonder());

    }

    @Override
    public void registerTags(PonderTagRegistrationHelper<ResourceLocation> helper) {
        var HELPER = helper.withKeyFunction(BuiltInRegistries.ITEM::getKey);

        HELPER.addToTag(AllCreatePonderTags.HIGH_LOGISTICS)
                .add(RepackagedBlocks.BATTERY_CHARGER.get().asItem())
                .add(RepackagedBlocks.PACKAGE_SHELF.get().asItem())
                .add(RepackagedBlocks.PACKAGER_CONNECTOR.get().asItem());
    }
}
