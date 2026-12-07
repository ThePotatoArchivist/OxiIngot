package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.registry.OxiIngotModItemIds
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags
import net.minecraft.core.HolderLookup
import net.minecraft.data.tags.TagAppender
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.ItemTags
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import java.util.concurrent.CompletableFuture

class ModItemTagsProvider(output: FabricPackOutput, registryLookupFuture: CompletableFuture<HolderLookup.Provider>) :
    FabricTagsProvider.ItemTagsProvider(output, registryLookupFuture) {

    override fun addTags(registries: HolderLookup.Provider) {
        tag(ItemTags.COPPER_TOOL_MATERIALS) {
            OxiIngotModItemIds.COPPER_INGOT.forEachExceptBase { +it }
        }
        tag(ItemTags.REPAIRS_COPPER_ARMOR) {
            OxiIngotModItemIds.COPPER_INGOT.forEachExceptBase { +it }
        }
        tag(ItemTags.METAL_NUGGETS) {
            OxiIngotModItemIds.COPPER_NUGGET.forEachExceptBase { +it }
        }
        tag(ItemTags.TRIM_MATERIALS) {
            +OxiIngotModItemIds.COPPER_INGOT.waxed.unaffected
        }
        tag(ConventionalItemTags.COPPER_INGOTS) {
            OxiIngotModItemIds.COPPER_INGOT.forEachExceptBase { +it }
        }
        tag(ConventionalItemTags.COPPER_NUGGETS) {
            OxiIngotModItemIds.COPPER_NUGGET.forEachExceptBase { +it }
        }
    }

    fun tag(tag: TagKey<Item>, init: TagAppender<Item>.() -> Unit) {
        builder(tag).init()
    }

    context(builder: TagAppender<Item>)
    operator fun ResourceKey<Item>.unaryPlus() {
        builder.add(this)
    }
}