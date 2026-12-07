package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.registry.OxiIngotModItems
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.minecraft.client.data.models.BlockModelGenerators
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ItemModelUtils.plainModel
import net.minecraft.client.data.models.model.ModelLocationUtils.getModelLocation
import net.minecraft.client.data.models.model.ModelTemplates
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.WeatheringCopperCollection

class ModModelProvider(output: FabricPackOutput) : FabricModelProvider(output) {
    override fun generateBlockStateModels(blockModelGenerators: BlockModelGenerators) {}

    override fun generateItemModels(itemModelGenerators: ItemModelGenerators) {
        context(itemModelGenerators) {
            generateWeatheringModels(OxiIngotModItems.COPPER_INGOT)
            generateWeatheringModels(OxiIngotModItems.COPPER_NUGGET)
        }
    }

    context(itemModelGenerators: ItemModelGenerators)
    fun generateWeatheringModels(collection: WeatheringCopperCollection<Item>) {
        itemModelGenerators.itemModelOutput.accept(collection.waxed.unaffected, plainModel(getModelLocation(collection.weathering.unaffected)))
        generateSharedModel(collection.weathering.exposed, collection.waxed.exposed)
        generateSharedModel(collection.weathering.weathered, collection.waxed.weathered)
        generateSharedModel(collection.weathering.oxidized, collection.waxed.oxidized)
    }

    context(itemModelGenerators: ItemModelGenerators)
    fun generateSharedModel(base: Item, shared: Item) {
        val model = plainModel(itemModelGenerators.createFlatItemModel(base, ModelTemplates.FLAT_ITEM))
        itemModelGenerators.itemModelOutput.accept(base, model)
        itemModelGenerators.itemModelOutput.accept(shared, model)
    }
}