package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.registry.OxiIngotModItems
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.fabricmc.fabric.api.recipe.v1.ingredient.DefaultCustomIngredients
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions.allModsLoaded
import net.minecraft.advancements.Advancement
import net.minecraft.core.Holder
import net.minecraft.core.HolderLookup
import net.minecraft.data.recipes.RecipeProvider
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Item
import net.minecraft.world.item.crafting.Ingredient
import net.minecraft.world.item.crafting.Recipe
import vectorwing.farmersdelight.common.crafting.ingredient.ItemAbilityIngredient
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder.cuttingRecipe
import vectorwing.farmersdelight.refabricated.ItemAbility
import java.util.concurrent.CompletableFuture

class ModFDRecipeProvider(output: FabricPackOutput, registriesFuture: CompletableFuture<HolderLookup.Provider>) :
    FabricRecipeProvider(output, registriesFuture) {

    override fun createRecipeProvider(
        registries: HolderLookup.Provider,
        recipes: BootstrapContext<Recipe<*>>,
        advancements: BootstrapContext<Advancement>
    ): RecipeProvider = object : RecipeProvider(recipes, advancements) {
        val fdOutput = withConditions(output, allModsLoaded("farmersdelight"))

        override fun buildRecipes() {
            OxiIngotModItems.COPPER_INGOT.zipUnwaxedWaxed { unwaxed, waxed ->
                axeCutting(waxed, unwaxed, SoundEvents.AXE_WAX_OFF)
            }
            OxiIngotModItems.COPPER_INGOT.weathering.progressMapping { before, after ->
                axeCutting(after, before, SoundEvents.AXE_SCRAPE)
            }
            OxiIngotModItems.COPPER_NUGGET.zipUnwaxedWaxed { unwaxed, waxed ->
                axeCutting(waxed, unwaxed, SoundEvents.AXE_WAX_OFF)
            }
            OxiIngotModItems.COPPER_NUGGET.weathering.progressMapping { before, after ->
                axeCutting(after, before, SoundEvents.AXE_SCRAPE)
            }
        }

        private fun axeCutting(input: Item, result: Item, sound: Holder<SoundEvent>) {
            cuttingRecipe(Ingredient.of(input), DefaultCustomIngredients.any(
                ItemAbilityIngredient(ItemAbility.AXE_STRIP).toVanilla(),
                Ingredient.of(registries.getOrThrow(ItemTags.AXES))
            ), result)
                .addSound(sound)
                .save(fdOutput)
        }
    }

    override fun getName(): String = "Farmer's Delight Compat Recipes"
}