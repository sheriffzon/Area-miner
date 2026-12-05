package com.sheriffzon.areaminer;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.core.Registry;

/** Registry entries owned by Area Miner. */
public final class ModItems {
    public static final Item AREA_SELECTOR = register("area_selector",
            new AreaSelectorItem(new Item.Properties().setId(
                    ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(AreaMiner.MOD_ID, "area_selector")))));

    private ModItems() { }

    private static Item register(String path, Item item) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM, ResourceLocation.fromNamespaceAndPath(AreaMiner.MOD_ID, path));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void initialize() {
        // Referencing this method forces static registration before use.
    }
}
