package net.liukrast.repackaged.datagen;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import net.liukrast.repackaged.content.module.ModuleEnabledCondition;
import net.liukrast.repackaged.content.module.RepackagedModule;
import net.liukrast.repackaged.registry.RepackagedBlocks;
import net.liukrast.repackaged.registry.RepackagedItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.crafting.ConditionalRecipe;
import net.minecraftforge.common.crafting.conditions.ICondition;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class RepackagedRecipeProvider extends RecipeProvider {
    public RepackagedRecipeProvider(PackOutput output) {
        super(output);
    }

    private static Consumer<FinishedRecipe> withCondition(Consumer<FinishedRecipe> output, ICondition condition) {
        return recipe -> ConditionalRecipe.builder()
                .addCondition(condition)
                .addRecipe(recipe)
                .generateAdvancement()
                .build(output, recipe.getId());
    }

    @Override
    protected void buildRecipes(@NotNull Consumer<FinishedRecipe> output) {
        Consumer<FinishedRecipe> fluid = withCondition(output, new ModuleEnabledCondition(RepackagedModule.FLUID));
        Consumer<FinishedRecipe> energy = withCondition(output, new ModuleEnabledCondition(RepackagedModule.ENERGY));
        /*
        The holy recipe
        A dev who forgot the recipe, a disassembly drone and a cat discussing the recipe for a block that connects and transports packages.
        */
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, RepackagedBlocks.PACKAGER_CONNECTOR.get())
                .pattern(" a ")
                .pattern("cbc")
                .pattern(" a ")
                .define('a', Items.IRON_NUGGET)
                .define('b', AllItems.CARDBOARD)
                .define('c', AllItems.IRON_SHEET)
                .unlockedBy("has_cardboard", has(AllItems.CARDBOARD)).save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, RepackagedBlocks.FLUID_PACKAGER.get())
                .pattern(" a ")
                .pattern("aba")
                .pattern("cac")
                .define('a', Items.COPPER_INGOT)
                .define('b', AllBlocks.CARDBOARD_BLOCK)
                .define('c', Items.REDSTONE)
                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT)).save(fluid);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, RepackagedBlocks.BATTERY_CHARGER.get())
                .pattern(" a ")
                .pattern("aba")
                .pattern("cac")
                .define('a', AllItems.BRASS_INGOT)
                .define('b', AllBlocks.CARDBOARD_BLOCK)
                .define('c', Items.REDSTONE)
                .unlockedBy("has_brass_ingot", has(AllItems.BRASS_INGOT)).save(energy);
        
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, RepackagedBlocks.PACKAGE_SHELF.get())
                .pattern("a").pattern("b")
                .define('a', AllItems.ELECTRON_TUBE)
                .define('b', AllBlocks.PACKAGER)
                .unlockedBy("has_packager", has(AllBlocks.PACKAGER)).save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, RepackagedItems.FLUID_GAUGE.get())
                .requires(AllBlocks.FACTORY_GAUGE).requires(AllItems.COPPER_SHEET)
                .unlockedBy("has_factory_gauge", has(AllBlocks.FACTORY_GAUGE)).save(fluid);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, RepackagedItems.FLUID_GAUGE.get())
                .requires(RepackagedItems.FLUID_GAUGE.get())
                .unlockedBy("has_fluid_gauge", has(RepackagedItems.FLUID_GAUGE.get())).save(fluid, "repackaged:fluid_gauge_clear");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, RepackagedItems.ENERGY_GAUGE.get())
                .requires(AllBlocks.FACTORY_GAUGE).requires(AllItems.BRASS_SHEET)
                .unlockedBy("has_factory_gauge", has(AllBlocks.FACTORY_GAUGE)).save(energy);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, RepackagedItems.ENERGY_GAUGE.get())
                .requires(RepackagedItems.ENERGY_GAUGE.get())
                .unlockedBy("has_energy_gauge", has(RepackagedItems.ENERGY_GAUGE.get())).save(energy, "repackaged:energy_gauge_clear");
    }
}
