package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.registry.OxiIngotModItems
import archives.tater.oxiingot.util.WeatheringCopperCollectionUtil.zipApplyExceptBase
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags
import net.minecraft.advancements.Advancement
import net.minecraft.core.HolderLookup
import net.minecraft.data.recipes.*
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import net.minecraft.world.item.crafting.Ingredient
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

            OxiIngotModItems.COPPER_INGOT.zipUnwaxedWaxed { unwaxed, waxed ->
                shapeless(RecipeCategory.MISC, waxed, id = getConversionRecipeName(waxed, Items.HONEYCOMB)) {
                    requires(unwaxed)
                    requires(Items.HONEYCOMB)

                    group("waxed_copper_ingot")

                    unlockedBy(unwaxed)
                }
            }

            OxiIngotModItems.COPPER_NUGGET.zipUnwaxedWaxed { unwaxed, waxed ->
                shapeless(RecipeCategory.MISC, waxed, id = getConversionRecipeName(waxed, Items.HONEYCOMB)) {
                    requires(unwaxed)
                    requires(Items.HONEYCOMB)

                    group("waxed_copper_nugget")

                    unlockedBy(unwaxed)
                }
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, Items.COPPER_BLOCK) { ingot, block ->
                nineBlockStorageRecipesRecipesWithCustomUnpacking(
                    RecipeCategory.MISC,
                    ingot,
                    RecipeCategory.BUILDING_BLOCKS,
                    block,
                    getSimpleRecipeName(ingot),
                    getItemName(ingot)
                )
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_NUGGET, OxiIngotModItems.COPPER_INGOT) { nugget, ingot ->
                nineBlockStorageRecipesWithCustomPacking(
                    RecipeCategory.MISC,
                    nugget,
                    RecipeCategory.MISC,
                    ingot,
                    "${getItemName(ingot)}_from_nuggets",
                    getItemName(ingot)
                )
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, Items.COPPER_BARS) { ingot, bars ->
                shaped(RecipeCategory.DECORATIONS, bars, 16) {
                    pattern("###")
                    pattern("###")

                    define('#', ingot)

                    unlockedBy(ingot)
                }
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, OxiIngotModItems.COPPER_NUGGET, Items.COPPER_CHAIN) { ingot, nugget, chain ->
                shaped(RecipeCategory.DECORATIONS, chain) {
                    pattern("N")
                    pattern("I")
                    pattern("N")

                    define('N', nugget)
                    define('I', ingot)

                    unlockedBy(ingot)
                    unlockedBy(nugget)
                }
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, Items.COPPER_CHEST) { ingot, chest ->
                shaped(RecipeCategory.DECORATIONS, chest) {
                    pattern("###")
                    pattern("#X#")
                    pattern("###")

                    define('#', ingot)
                    define('X', ConventionalItemTags.WOODEN_CHESTS)

                    unlockedBy(chest)
                }
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, Items.COPPER_DOOR) { ingot, door ->
                shaped(RecipeCategory.DECORATIONS, door, 3) {
                    pattern("##")
                    pattern("##")
                    pattern("##")

                    define('#', ingot)

                    unlockedBy(ingot)
                }
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, Items.COPPER_TRAPDOOR) { ingot, trapdoor ->
                shaped(RecipeCategory.DECORATIONS, trapdoor) {
                    pattern("##")
                    pattern("##")

                    define('#', ingot)

                    unlockedBy(ingot)
                }
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, Items.LIGHTNING_ROD) { ingot, lightningRod ->
                shaped(RecipeCategory.REDSTONE, lightningRod) {
                    pattern("#")
                    pattern("#")
                    pattern("#")

                    define('#', ingot)

                    unlockedBy(ingot)
                }
            }

            zipApplyExceptBase(OxiIngotModItems.COPPER_NUGGET, Items.COPPER_LANTERN) { nugget, lantern ->
                shaped(RecipeCategory.DECORATIONS, lantern) {
                    pattern("XXX")
                    pattern("X#X")
                    pattern("XXX")

                    define('X', nugget)
                    define('#', Items.COPPER_TORCH)

                    unlockedBy(Items.COPPER_TORCH)
                }
            }

            shaped(RecipeCategory.TOOLS, Items.BRUSH) {
                pattern("X")
                pattern("#")
                pattern("I")

                define('X', ConventionalItemTags.FEATHERS)
                define('#', ConventionalItemTags.COPPER_INGOTS)
                define('I', ConventionalItemTags.WOODEN_RODS)

                unlockedBy(Items.COPPER_INGOT, ConventionalItemTags.COPPER_INGOTS)
            }

            shaped(RecipeCategory.TOOLS, Items.SPYGLASS) {
                pattern("#")
                pattern("X")
                pattern("X")

                define('#', ConventionalItemTags.AMETHYST_GEMS)
                define('X', ConventionalItemTags.COPPER_INGOTS)

                unlockedBy(Items.AMETHYST_SHARD, ConventionalItemTags.AMETHYST_GEMS)
            }

            shaped(RecipeCategory.COMBAT, Items.COPPER_HELMET) {
                pattern("XXX")
                pattern("X X")

                define('X', ConventionalItemTags.COPPER_INGOTS)

                unlockedBy(Items.COPPER_INGOT, ConventionalItemTags.COPPER_INGOTS)
            }

            shaped(RecipeCategory.COMBAT, Items.COPPER_CHESTPLATE) {
                pattern("X X")
                pattern("XXX")
                pattern("XXX")

                define('X', ConventionalItemTags.COPPER_INGOTS)

                unlockedBy(Items.COPPER_INGOT, ConventionalItemTags.COPPER_INGOTS)
            }

            shaped(RecipeCategory.COMBAT, Items.COPPER_LEGGINGS) {
                pattern("XXX")
                pattern("X X")
                pattern("X X")

                define('X', ConventionalItemTags.COPPER_INGOTS)

                unlockedBy(Items.COPPER_INGOT, ConventionalItemTags.COPPER_INGOTS)
            }

            shaped(RecipeCategory.COMBAT, Items.COPPER_BOOTS) {
                pattern("X X")
                pattern("X X")

                define('X', ConventionalItemTags.COPPER_INGOTS)

                unlockedBy(Items.COPPER_INGOT, ConventionalItemTags.COPPER_INGOTS)
            }

            shaped(RecipeCategory.DECORATIONS, Items.COPPER_TORCH, 4) {
                pattern("C")
                pattern("X")
                pattern("#")

                define('C', ConventionalItemTags.COPPER_NUGGETS)
                define('X', Ingredient.of(Items.COAL, Items.CHARCOAL))
                define('#', ConventionalItemTags.WOODEN_RODS)

                unlockedBy(Items.COPPER_NUGGET, ConventionalItemTags.COPPER_NUGGETS)
            }
        }

        fun RecipeBuilder.unlockedBy(item: ItemLike) {
            unlockedBy(getHasName(item), has(item))
        }

        fun RecipeBuilder.unlockedBy(nameItem: ItemLike, tag: TagKey<Item>) {
            unlockedBy(getHasName(nameItem), has(tag))
        }

        fun shapeless(category: RecipeCategory, items: ItemLike, count: Int = 1, id: String? = null, init: ShapelessRecipeBuilder.() -> Unit) {
            with (shapeless(category, items, count)) {
                init()
                if (id == null)
                    save(output)
                else
                    save(output, id)
            }
        }

        fun shaped(category: RecipeCategory, item: ItemLike, count: Int = 1, init: ShapedRecipeBuilder.() -> Unit) {
            shaped(category, item, count)
                .apply(init)
                .save(output)
        }
    }
}