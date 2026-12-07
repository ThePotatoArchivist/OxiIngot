package archives.tater.oxiingot.registry;

import archives.tater.oxiingot.OxiIngot;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import static net.minecraft.util.Util.makeDescriptionId;

public interface OxiIngotModCreativeTabs {
    CreativeModeTab OXIINGOT = register("oxiingot", FabricCreativeModeTab.builder()
            .icon(OxiIngotModItems.COPPER_INGOT.weathering().oxidized()::getDefaultInstance)
            .displayItems((_, output) -> {
                OxiIngotModItems.COPPER_INGOT.forEach(output::accept);
                OxiIngotModItems.COPPER_NUGGET.forEach(output::accept);
            })
    );

    private static CreativeModeTab register(String path, CreativeModeTab.Builder builder) {
        var id = OxiIngot.id(path);
        return Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id, builder
                .title(Component.translatable(makeDescriptionId("itemGroup", id)))
                .build());
    }

    static void init() {

    }
}
