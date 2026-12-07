package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.OxiIngot
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object OxiIngotDataGenerator : DataGeneratorEntrypoint {
	override fun getEffectiveModId() = OxiIngot.MOD_ID

	override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
		with (fabricDataGenerator.createPack()) {
			addProvider(::ModModelProvider)
			addProvider(::ModLanguageProvider)

			addProvider(::ModItemTagsProvider)
			addProvider(::ModRecipeProvider)
			addProvider(::ModFDRecipeProvider)
		}
	}
}