package net.liukrast.repackaged.compat;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.runtime.IJeiRuntime;
import net.liukrast.repackaged.content.module.RepackagedModule;
import net.minecraft.world.item.ItemStack;
import java.util.Arrays;
import java.util.List;
import com.simibubi.create.content.logistics.redstoneRequester.RedstoneRequesterScreen;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import net.liukrast.repackaged.Repackaged;
import net.liukrast.repackaged.compat.jei.GhostFluidHandler;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.system.NonnullDefault;

@SuppressWarnings("unused")
@NonnullDefault
@JeiPlugin
public class JeiCompat implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return Repackaged.CONSTANTS.id("jei_plugin");
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGhostIngredientHandler(RedstoneRequesterScreen.class, new GhostFluidHandler());
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime runtime) {
        List<ItemStack> hidden = Arrays.stream(RepackagedModule.values())
                .filter(module -> !module.isEnabled())
                .flatMap(RepackagedModule::items)
                .map(like -> new ItemStack(like.asItem()))
                .toList();
        if(!hidden.isEmpty())
            runtime.getIngredientManager().removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, hidden);
    }
}
