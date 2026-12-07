package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.registry.OxiIngotModCreativeTabs
import archives.tater.oxiingot.registry.OxiIngotModItems
import archives.tater.oxiingot.util.WeatheringCopperCollectionUtil.zipApplyExceptBase
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.contents.TranslatableContents
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.level.block.WeatheringCopperCollection
import java.util.concurrent.CompletableFuture

class ModLanguageProvider(packOutput: FabricPackOutput, registryLookup: CompletableFuture<HolderLookup.Provider>) :
    FabricLanguageProvider(packOutput, registryLookup) {

    override fun generateTranslations(registryLookup: HolderLookup.Provider, translationBuilder: TranslationBuilder) {
        zipApplyExceptBase(OxiIngotModItems.COPPER_INGOT, PREFIXES) { item, prefix ->
            translationBuilder.add(item, "${prefix}Copper Ingot")
        }
        zipApplyExceptBase(OxiIngotModItems.COPPER_NUGGET, PREFIXES) { item, prefix ->
            translationBuilder.add(item, "${prefix}Copper Nugget")
        }
        translationBuilder.add(OxiIngotModCreativeTabs.OXIINGOT, "OxiIngot")
    }

    companion object {
        val STATE_PREFIXES = WeatheringCopperCollection.ByState("", "Exposed ", "Weathered ", "Oxidized ")
        val PREFIXES = WeatheringCopperCollection(STATE_PREFIXES, STATE_PREFIXES.map { "Waxed $it" })

        fun TranslationBuilder.add(creativeModeTab: CreativeModeTab, value: String) {
            add(creativeModeTab.displayName, value)
        }

        fun TranslationBuilder.add(translatable: Component, value: String) {
            add((translatable.contents as TranslatableContents).key, value)
        }
    }
}