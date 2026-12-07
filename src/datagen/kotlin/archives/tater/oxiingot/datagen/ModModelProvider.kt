package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.registry.OxiIngotModItems
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.minecraft.client.data.models.BlockModelGenerators
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ItemModelUtils.plainModel
import net.minecraft.client.data.models.model.ModelLocationUtils.getModelLocation
import net.minecraft.client.data.models.model.ModelTemplate
import net.minecraft.client.data.models.model.ModelTemplates
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.WeatheringCopperCollection

class ModModelProvider(output: FabricPackOutput) : FabricModelProvider(output) {
    override fun generateBlockStateModels(blockModelGenerators: BlockModelGenerators) {}

    override fun generateItemModels(itemModelGenerators: ItemModelGenerators) {
        with(itemModelGenerators) {
            generateWeatheringModels(OxiIngotModItems.COPPER_INGOT)
            generateWeatheringModels(OxiIngotModItems.COPPER_NUGGET)
        }
    }

    fun ItemModelGenerators.generateWeatheringModels(collection: WeatheringCopperCollection<Item>) {
        itemModelOutput.accept(collection.waxed.unaffected, plainModel(getModelLocation(collection.weathering.unaffected)))
        generateSharedFlatItemModel(collection.weathering.exposed, collection.waxed.exposed, ModelTemplates.FLAT_ITEM)
        generateSharedFlatItemModel(collection.weathering.weathered, collection.waxed.weathered, ModelTemplates.FLAT_ITEM)
        generateSharedFlatItemModel(collection.weathering.oxidized, collection.waxed.oxidized, ModelTemplates.FLAT_ITEM)
    }

    fun ItemModelGenerators.generateSharedFlatItemModel(base: Item, shared: Item, template: ModelTemplate) {
        val model = plainModel(createFlatItemModel(base, template))
        itemModelOutput.accept(base, model)
        itemModelOutput.accept(shared, model)
    }
}