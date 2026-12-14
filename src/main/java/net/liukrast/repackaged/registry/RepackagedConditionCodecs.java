package net.liukrast.repackaged.registry;

import com.mojang.serialization.MapCodec;
import net.liukrast.repackaged.Repackaged;
import net.liukrast.repackaged.content.module.ModuleEnabledCondition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class RepackagedConditionCodecs {
    private RepackagedConditionCodecs() {}

    private static final DeferredRegister<MapCodec<? extends ICondition>> REGISTER = DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, Repackaged.CONSTANTS.getModId());

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<ModuleEnabledCondition>> MODULE_ENABLED = REGISTER.register("module_enabled", () -> ModuleEnabledCondition.CODEC);

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }
}
