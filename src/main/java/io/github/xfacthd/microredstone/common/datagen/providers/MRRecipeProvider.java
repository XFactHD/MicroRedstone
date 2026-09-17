package io.github.xfacthd.microredstone.common.datagen.providers;

import io.github.xfacthd.microredstone.common.MRContent;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.Tags;

public final class MRRecipeProvider extends RecipeProvider {
    public MRRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.REDSTONE, MRContent.BLOCK_MICROCHIP.value(), 4)
                .pattern("SRS")
                .pattern("RGR")
                .pattern("SRS")
                .define('S', Items.SMOOTH_STONE_SLAB)
                .define('R', Tags.Items.DUSTS_REDSTONE)
                .define('G', Tags.Items.INGOTS_GOLD)
                .unlockedBy("hasRedstone", has(Tags.Items.DUSTS_REDSTONE))
                .save(output);

        shaped(RecipeCategory.REDSTONE, MRContent.BLOCK_CIRCUIT_WORKBENCH.value())
                .pattern("I")
                .pattern("C")
                .define('I', MRContent.ITEM_INTEGRATED_CIRCUIT.value())
                .define('C', Items.CRAFTING_TABLE)
                .unlockedBy("hasIntegratedCircuit", has(MRContent.ITEM_INTEGRATED_CIRCUIT.value()))
                .save(output);

        shaped(RecipeCategory.REDSTONE, MRContent.ITEM_INTEGRATED_CIRCUIT.value())
                .pattern("GRG")
                .pattern("RCR")
                .pattern("GRG")
                .define('G', Tags.Items.NUGGETS_GOLD)
                .define('R', Tags.Items.DUSTS_REDSTONE)
                .define('C', Items.COMPARATOR)
                .unlockedBy("hasComparator", has(Items.COMPARATOR))
                .save(output);
    }
}
