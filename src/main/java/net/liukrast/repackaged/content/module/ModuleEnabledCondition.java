package net.liukrast.repackaged.content.module;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.liukrast.repackaged.Repackaged;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;

import java.util.Arrays;

public record ModuleEnabledCondition(RepackagedModule module) implements ICondition {
    public static final ResourceLocation ID = Repackaged.CONSTANTS.id("module_enabled");

    @Override
    public ResourceLocation getID() {
        return ID;
    }

    @Override
    public boolean test(IContext context) {
        return module.isEnabled();
    }

    public static final class Serializer implements IConditionSerializer<ModuleEnabledCondition> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {}

        @Override
        public void write(JsonObject json, ModuleEnabledCondition value) {
            json.addProperty("module", value.module().getSerializedName());
        }

        @Override
        public ModuleEnabledCondition read(JsonObject json) {
            String name = GsonHelper.getAsString(json, "module");
            return Arrays.stream(RepackagedModule.values())
                    .filter(module -> module.getSerializedName().equals(name))
                    .findFirst()
                    .map(ModuleEnabledCondition::new)
                    .orElseThrow(() -> new JsonParseException("Unknown Repackaged module: " + name));
        }

        @Override
        public ResourceLocation getID() {
            return ID;
        }
    }
}
