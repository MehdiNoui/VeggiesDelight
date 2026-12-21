package net.mehdinoui.veggiesdelight.data.recipe;

import net.mehdinoui.veggiesdelight.VeggiesDelight;
import net.mehdinoui.veggiesdelight.common.registry.ModItems;
import net.mehdinoui.veggiesdelight.common.tag.VDCommonTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;

import java.util.stream.Stream;

import static vectorwing.farmersdelight.data.recipe.CookingRecipes.SMALL_EXP;
import static vectorwing.farmersdelight.data.recipe.CookingRecipes.MEDIUM_EXP;
import static vectorwing.farmersdelight.data.recipe.CookingRecipes.LARGE_EXP;

import static vectorwing.farmersdelight.data.recipe.CookingRecipes.FAST_COOKING;
import static vectorwing.farmersdelight.data.recipe.CookingRecipes.NORMAL_COOKING;
import static vectorwing.farmersdelight.data.recipe.CookingRecipes.SLOW_COOKING;

public class ModCookingRecipes {
    public static void register(RecipeOutput output) {
        cookingMeals(output);
        cookMiscellaneous(output);
        cookDrinks(output);
    }
    private static void cookingMeals(RecipeOutput output) {
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BROCCOLI_SOUP.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_BROCCOLI)
                .addIngredient(VDCommonTags.CROPS_BROCCOLI)
                .addIngredient(Tags.Items.DRINKS_MILK)
                .unlockedByItems("has_broccoli",ModItems.BROCCOLI.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/broccoli_soup")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.CACCIATORE.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_BELLPEPPER)
                .addIngredient(CommonTags.Items.FOODS_RAW_CHICKEN)
                .addIngredient(CommonTags.Items.CROPS_TOMATO)
                .unlockedByItems("has_bellpepper",ModItems.BELLPEPPER.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/cacciatore")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.CAULIFLOWER_KUKU.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(ModItems.CAULIFLOWER.get())
                .addIngredient(CommonTags.Items.CROPS_ONION)
                .addIngredient(VDCommonTags.CROPS_GARLIC)
                .addIngredient(Tags.Items.DRINKS_MILK)
                .unlockedByItems("has_cauliflower", ModItems.CAULIFLOWER.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/cauliflower_kuku")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.CAULIFLOWER_SOUP.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_CAULIFLOWER)
                .addIngredient(VDCommonTags.CROPS_CAULIFLOWER)
                .addIngredient(Tags.Items.DRINKS_MILK)
                .unlockedByItems("has_cauliflower", ModItems.CAULIFLOWER.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/cauliflower_soup")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.FISH_AND_CHIPS.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(CommonTags.Items.FOODS_SAFE_RAW_FISH)
                .addIngredient(Tags.Items.CROPS_POTATO)
                .addIngredient(Tags.Items.EGGS)
                .unlockedByAnyIngredient(Items.COD,Items.SALMON)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/fish_and_chips")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.GARLIC_CHICKEN_STEW.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_GARLIC)
                .addIngredient(CommonTags.Items.FOODS_COOKED_CHICKEN)
                .addIngredient(Tags.Items.DRINKS_MILK)
                .unlockedByAnyIngredient(ModItems.GARLIC.get(),ModItems.GARLIC_CLOVE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/garlic_chicken_stew")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.MASHED_POTATOES.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_SWEET_POTATO)
                .addIngredient(Tags.Items.CROPS_POTATO)
                .addIngredient(Tags.Items.DRINKS_MILK)
                .unlockedByAnyIngredient(Items.POTATO,ModItems.SWEET_POTATO.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/mashed_potatoes")));

        // Re-added LASAGNA_PAN (was missing in the latest provided code)
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.LASAGNA_PAN.get(), 1, SLOW_COOKING, LARGE_EXP, Items.BOWL)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .addIngredient(CommonTags.Items.FOODS_DOUGH)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.TOMATO_SAUCE.get())
                .addIngredient(Tags.Items.DRINKS_MILK)
                .addIngredient(Ingredient.fromValues(Stream.of(
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_BACON),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_BEEF),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_CHICKEN),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_MUTTON),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_PORK)
                )))
                .addIngredient(Ingredient.fromValues(Stream.of(
                        new Ingredient.TagValue(VDCommonTags.CROPS_BELLPEPPER),
                        new Ingredient.TagValue(Tags.Items.CROPS_CARROT),
                        new Ingredient.TagValue(CommonTags.Items.CROPS_ONION),
                        new Ingredient.TagValue(VDCommonTags.CROPS_ZUCCHINI)
                )))
                .unlockedByItems("has_sauce",vectorwing.farmersdelight.common.registry.ModItems.TOMATO_SAUCE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/lasagna_pan")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.PASTA_WITH_BROCCOLI.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_BROCCOLI)
                .addIngredient(CommonTags.Items.FOODS_PASTA)
                .addIngredient(Tags.Items.DRINKS_MILK)
                .unlockedByItems("has_pasta",vectorwing.farmersdelight.common.registry.ModItems.RAW_PASTA.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/pasta_with_broccoli")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.POTATO_NOODLES.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(ModItems.POTATO_NOODLE.get())
                .addIngredient(ModItems.POTATO_NOODLE.get())
                .addIngredient(Ingredient.fromValues(Stream.of(
                        new Ingredient.TagValue(VDCommonTags.CROPS_GARLIC),
                        new Ingredient.TagValue(CommonTags.Items.CROPS_ONION)
                )))
                .unlockedByItems("has_noodle",ModItems.POTATO_NOODLE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/potato_noodles")));

         CookingPotRecipeBuilder.cookingPotRecipe(ModItems.RICE_AND_VEGETABLES.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(CommonTags.Items.CROPS_RICE)
                .addIngredient(Tags.Items.CROPS_CARROT)
                .addIngredient(CommonTags.Items.CROPS_ONION)
                .addIngredient(VDCommonTags.CROPS_ZUCCHINI)
                .addIngredient(Tags.Items.FOODS_VEGETABLE)
                 .unlockedByItems("has_rice",  vectorwing.farmersdelight.common.registry.ModItems.RICE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/rice_and_vegetables")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.ROASTED_VEGETABLES.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(Tags.Items.CROPS_POTATO)
                .addIngredient(Tags.Items.CROPS_CARROT)
                .addIngredient(CommonTags.Items.CROPS_ONION)
                .addIngredient(CommonTags.Items.CROPS_TOMATO)
                .addIngredient(Tags.Items.FOODS_VEGETABLE)
                .addIngredient(VDCommonTags.CROPS_BELLPEPPER)
                .unlockedByAnyIngredient(
                        Items.POTATO,Items.CARROT,
                        ModItems.BELLPEPPER.get(),
                        vectorwing.farmersdelight.common.registry.ModItems.TOMATO.get(),
                        vectorwing.farmersdelight.common.registry.ModItems.ONION.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/roasted_veggies")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.SHAKSHOUKA.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_BELLPEPPER)
                .addIngredient(CommonTags.Items.CROPS_ONION)
                .addIngredient(CommonTags.Items.CROPS_TOMATO)
                .addIngredient(Tags.Items.EGGS)
                .unlockedByItems("has_bellpepper",ModItems.BELLPEPPER.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/shakshouka")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.STUFFED_BELLPEPPERS_BLOCK.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(ModItems.BELLPEPPER.get())
                .addIngredient(ModItems.BELLPEPPER.get())
                .addIngredient(ModItems.BELLPEPPER.get())
                .addIngredient(CommonTags.Items.CROPS_TOMATO)
                .addIngredient(Ingredient.fromValues(Stream.of(
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_BEEF),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_CHICKEN),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_MUTTON)
                )))
                .unlockedByItems("has_bellpepper",ModItems.BELLPEPPER.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/stuffed_bellpeppers")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.STUFFED_ZUCCHINIS.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(ModItems.ZUCCHINI.get())
                .addIngredient(ModItems.ZUCCHINI.get())
                .addIngredient(CommonTags.Items.CROPS_TOMATO)
                .addIngredient(Ingredient.fromValues(Stream.of(
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_BEEF),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_CHICKEN),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_MUTTON)
                )))
                .unlockedByItems("has_zucchini",ModItems.ZUCCHINI.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/stuffed_zucchinis")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.TURNIP_BEEF_STEW.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_TURNIP)
                .addIngredient(Tags.Items.CROPS_CARROT)
                .addIngredient(CommonTags.Items.FOODS_RAW_BEEF)
                .unlockedByItems("has_turnip",ModItems.TURNIP.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/turnip_beef_stew")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.TURNIP_CAKE.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(VDCommonTags.CROPS_TURNIP)
                .addIngredient(CommonTags.Items.CROPS_GRAIN)
                .addIngredient(CommonTags.Items.CROPS_RICE)
                .addIngredient(Ingredient.fromValues(Stream.of(
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_BACON),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_BEEF),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_CHICKEN),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_SAFE_RAW_FISH),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_MUTTON),
                        new Ingredient.TagValue(CommonTags.Items.FOODS_RAW_PORK)
                )))
                .unlockedByItems("has_turnip",ModItems.TURNIP.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/turnip_cake")));

    }
    private static void cookMiscellaneous(RecipeOutput output) {
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.GARLIC_STUFFED_MUSHROOMS.get(), 1, NORMAL_COOKING, MEDIUM_EXP)
                .addIngredient(VDCommonTags.CROPS_GARLIC)
                .addIngredient(CommonTags.Items.CROPS_CABBAGE)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .unlockedByItems("has_garlic",ModItems.GARLIC.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/garlic_stuffed_mushrooms")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.POTATO_NOODLE.get(), 3, FAST_COOKING, SMALL_EXP)
                .addIngredient(Tags.Items.CROPS_POTATO)
                .addIngredient(Tags.Items.CROPS_POTATO)
                .addIngredient(Tags.Items.CROPS_POTATO)
                .unlockedByAnyIngredient(Items.POTATO,ModItems.SWEET_POTATO.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/potato_noodle")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.SWEET_POTATO_PANCAKES.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.BOWL)
                .addIngredient(ModItems.SWEET_POTATO_DOUGH.get())
                .addIngredient(Items.HONEY_BOTTLE)
                .addIngredient(Tags.Items.DRINKS_MILK)
                .unlockedByItems("has_sweet_dough",ModItems.SWEET_POTATO_DOUGH.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/sweet_potato_pancakes")));
    }
    private static void cookDrinks(RecipeOutput output) {
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.CARROT_JUICE.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.GLASS_BOTTLE)
                .addIngredient(Tags.Items.CROPS_CARROT)
                .addIngredient(Tags.Items.CROPS_CARROT)
                .addIngredient(Items.SUGAR)
                .unlockedByItems("has_carrot",Items.CARROT)
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .save(output, String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/carrot_juice")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.DANDELION_JUICE.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.GLASS_BOTTLE)
                .addIngredient(ModItems.DANDELION_LEAF.get())
                .addIngredient(ModItems.DANDELION_LEAF.get())
                .addIngredient(Items.SUGAR_CANE)
                .unlockedByItems("has_dandelion",ModItems.DANDELION_LEAF.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/dandelion_juice")));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.TURNIP_WATER.get(), 1, NORMAL_COOKING, MEDIUM_EXP, Items.GLASS_BOTTLE)
                .addIngredient(VDCommonTags.CROPS_TURNIP)
                .addIngredient(VDCommonTags.CROPS_TURNIP)
                .addIngredient(Items.SUGAR)
                .unlockedByItems("has_turnip",ModItems.TURNIP.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .save(output,String.valueOf(ResourceLocation.fromNamespaceAndPath(VeggiesDelight.MOD_ID, "cooking/turnip_water")));
    }
}