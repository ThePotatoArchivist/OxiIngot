package archives.tater.oxiingot.registry;

import archives.tater.oxiingot.OxiIngot;

import net.minecraft.core.registries.Registries;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.WeatheringCopperCollection;

import static archives.tater.oxiingot.util.WeatheringCopperCollectionUtil.mapExceptBase;
import static net.minecraft.world.level.block.WeatheringCopperCollection.prefixWithState;

public interface OxiIngotModItemIds {
    WeatheringCopperCollection<ResourceKey<Item>> COPPER_INGOT = mapExceptBase(
            prefixWithState(WeatheringCopperCollection.create("copper_ingot")),
            OxiIngotModItemIds::create,
            ItemIds.COPPER_INGOT
    );

    WeatheringCopperCollection<ResourceKey<Item>> COPPER_NUGGET = mapExceptBase(
            prefixWithState(WeatheringCopperCollection.create("copper_nugget")),
            OxiIngotModItemIds::create,
            ItemIds.COPPER_NUGGET
    );

    private static ResourceKey<Item> create(String path) {
        return ResourceKey.create(Registries.ITEM, OxiIngot.id(path));
    }
}
