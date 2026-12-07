package archives.tater.oxiingot;

import archives.tater.oxiingot.registry.OxiIngotModCreativeTabs;
import archives.tater.oxiingot.registry.OxiIngotModItems;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OxiIngot implements ModInitializer {
    public static final String MOD_ID = "oxiingot";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        OxiIngotModItems.init();
        OxiIngotModCreativeTabs.init();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
