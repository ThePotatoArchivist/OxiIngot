package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.registry.OxiIngotModItems
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.minecraft.client.data.models.BlockModelGenerators
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ModelTemplates

class ModModelProvider(output: FabricPackOutput) : FabricModelProvider(output) {
    override fun generateBlockStateModels(blockModelGenerators: BlockModelGenerators) {}

    override fun generateItemModels(itemModelGenerators: ItemModelGenerators) {
        OxiIngotModItems.COPPER_INGOT.forEachExceptBase {
            itemModelGenerators.createFlatItemModel(it, ModelTemplates.FLAT_ITEM)
        }
        OxiIngotModItems.COPPER_NUGGET.forEachExceptBase {
            itemModelGenerators.createFlatItemModel(it, ModelTemplates.FLAT_ITEM)
        }
    }
}