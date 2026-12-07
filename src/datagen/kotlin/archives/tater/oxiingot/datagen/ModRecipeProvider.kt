package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.registry.OxiIngotModItems
import archives.tater.oxiingot.util.WeatheringCopperCollectionUtil.zipApplyExceptBase
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.minecraft.advancements.Advancement
import net.minecraft.core.HolderLookup
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.RecipeProvider
import net.minecraft.data.recipes.ShapedRecipeBuilder
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.item.Items
import net.minecraft.world.item.crafting.Recipe
import net.minecraft.world.level.ItemLike
import java.util.concurrent.CompletableFuture

class ModRecipeProvider(output: FabricPackOutput, registriesFuture: CompletableFuture<HolderLookup.Provider>) :
    FabricRecipeProvider(output, registriesFuture) {

    override fun createRecipeProvider(
        registries: HolderLookup.Provider,
        recipes: BootstrapContext<Recipe<*>>,
        advancements: BootstrapContext<Advancement>
    ): RecipeProvider = object : RecipeProvider(recipes, advancements) {
        override fun buildRecipes() {

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, Items.COPPER_BLOCK) { ingot, block ->
                nineBlockStorageRecipes(RecipeCategory.MISC, ingot, RecipeCategory.BUILDING_BLOCKS, block)
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, OxiIngotModItems.COPPER_NUGGET, Items.COPPER_CHAIN) { ingot, nugget, chain ->
                shaped(RecipeCategory.DECORATIONS, chain) {
                    pattern("N")
                    pattern("I")
                    pattern("N")

                    define('N', nugget)
                    define('I', ingot)

                    unlockedBy(getHasName(ingot), has(ingot))
                    unlockedBy(getHasName(nugget), has(nugget))
                }
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, Items.COPPER_CHEST) { ingot, chest ->
                shaped(RecipeCategory.DECORATIONS, chest) {
                    pattern("###")
                    pattern("#X#")
                    pattern("###")

                    define('#', ingot)
                    define('X', Items.CHEST)

                    unlockedBy(getHasName(chest), has(chest))
                }
            }
        }

        fun shaped(category: RecipeCategory, item: ItemLike, count: Int = 1, init: ShapedRecipeBuilder.() -> Unit) {
            shaped(category, item, count)
                .apply(init)
                .save(output)
        }
    }
}