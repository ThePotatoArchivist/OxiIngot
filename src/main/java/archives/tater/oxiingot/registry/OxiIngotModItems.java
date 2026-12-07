package archives.tater.oxiingot.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.minecraft.world.level.block.WeatheringCopperCollection;

import java.util.function.Function;

import static archives.tater.oxiingot.util.WeatheringCopperCollectionUtil.mapExceptBase;

public interface OxiIngotModItems {
    WeatheringCopperCollection<Item> COPPER_INGOT = mapExceptBase(
            OxiIngotModItemIds.COPPER_INGOT,
            key -> register(key, key == OxiIngotModItemIds.COPPER_INGOT.waxed().unaffected()
                    ? new Item.Properties().trimMaterial(TrimMaterials.COPPER)
                    : new Item.Properties()),
            Items.COPPER_INGOT
    );

    WeatheringCopperCollection<Item> COPPER_NUGGET = mapExceptBase(
            OxiIngotModItemIds.COPPER_NUGGET,
            OxiIngotModItems::register,
            Items.COPPER_NUGGET
    );

    private static Item register(ResourceKey<Item> key) {
        return register(key, new Item.Properties());
    }

    private static Item register(ResourceKey<Item> key, Item.Properties properties) {
        return register(key, Item::new, properties);
    }

    private static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> item, Item.Properties properties) {
        return Registry.register(BuiltInRegistries.ITEM, key, item.apply(properties.setId(key)));
    }

    static void init() {

    }
}
