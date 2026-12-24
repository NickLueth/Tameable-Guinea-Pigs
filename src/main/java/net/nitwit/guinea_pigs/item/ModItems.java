package net.nitwit.guinea_pigs.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.nitwit.guinea_pigs.GuineaPigs;
import net.nitwit.guinea_pigs.entity.ModEntities;
import net.nitwit.guinea_pigs.item.custom.DroppingsItem;

public class ModItems {

    // Custom item for guinea pig droppings
    public static final Item DROPPINGS = registerItem(
            "droppings",
            new DroppingsItem(
                    new Item.Settings().registryKey(RegistryKey.of(
                            Registries.ITEM.getKey(), Identifier.of(GuineaPigs.MOD_ID, "droppings")
                            )
                    )
            )
    );

    // Spawn egg for spawning guinea pigs
    public static final Item GUINEA_PIG_SPAWN_EGG = registerItem(
            "guinea_pig_spawn_egg",
            new SpawnEggItem(new Item.Settings().registryKey(
                    RegistryKey.of(Registries.ITEM.getKey(),
                            Identifier.of(GuineaPigs.MOD_ID, "guinea_pig_spawn_egg"))).spawnEgg(ModEntities.GUINEA_PIG)
            )
    );

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(GuineaPigs.MOD_ID, name), item);
    }

    public static void registerModItems() {
        GuineaPigs.LOGGER.info("Registering Mod Items for " + GuineaPigs.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(DROPPINGS);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> {
            entries.add(GUINEA_PIG_SPAWN_EGG);
        });
    }
}