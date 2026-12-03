package baguchi.twilight_crossbow.data.generator;

import baguchi.twilight_crossbow.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import twilightforest.init.TFItems;

public class CraftingGenerator extends RecipeProvider {
    public CraftingGenerator(HolderLookup.Provider lookupProvider, RecipeOutput output) {
        super(lookupProvider, output);
    }

    @Override
    protected void buildRecipes() {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(TFItems.ENDER_BOW), Ingredient.of(Items.ENDER_PEARL), RecipeCategory.COMBAT, ModItems.ENDER_CROSSBOW.asItem()
                )
                .unlocks("has_item", this.has(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE))
                .save(this.output, getItemName(ModItems.ENDER_CROSSBOW) + "_smithing");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(TFItems.ICE_BOW), Ingredient.of(Items.ICE), RecipeCategory.COMBAT, ModItems.ICE_CROSSBOW.asItem()
                )
                .unlocks("has_item", this.has(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE))
                .save(this.output, getItemName(ModItems.ICE_CROSSBOW) + "_smithing");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(TFItems.TRIPLE_BOW), Ingredient.of(Items.GOLD_INGOT), RecipeCategory.COMBAT, ModItems.TRIPLE_CROSSBOW.asItem()
                )
                .unlocks("has_item", this.has(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE))
                .save(this.output, getItemName(ModItems.TRIPLE_CROSSBOW) + "_smithing");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(TFItems.SEEKER_BOW), Ingredient.of(TFItems.STEELEAF_INGOT), RecipeCategory.COMBAT, ModItems.SEEKER_CROSSBOW.asItem()
                )
                .unlocks("has_item", this.has(ModItems.CROSSBOW_UPGRADE_SMITHING_TEMPLATE))
                .save(this.output, getItemName(ModItems.SEEKER_CROSSBOW) + "_smithing");

    }
}
