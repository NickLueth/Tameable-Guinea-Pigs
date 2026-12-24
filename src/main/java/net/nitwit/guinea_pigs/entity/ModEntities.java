
package net.nitwit.guinea_pigs.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.nitwit.guinea_pigs.GuineaPigs;
import net.nitwit.guinea_pigs.entity.custom.GuineaPigEntity;

public class ModEntities {

    public static final RegistryKey<EntityType<?>> GUINEA_PIG_KEY =
            RegistryKey.of(
                    Registries.ENTITY_TYPE.getKey(),
                    Identifier.of(GuineaPigs.MOD_ID, "guinea_pig")
            );

    public static final EntityType<GuineaPigEntity> GUINEA_PIG =
            Registry.register(
                    Registries.ENTITY_TYPE,
                    GUINEA_PIG_KEY,
                    EntityType.Builder.create(GuineaPigEntity::new, SpawnGroup.CREATURE)
                            .dimensions(0.6F, 0.4F)
                            .build(GUINEA_PIG_KEY)
            );

    public static void registerModEntities() {
        GuineaPigs.LOGGER.info("Registering Mod Entities for " + GuineaPigs.MOD_ID);
    }
}
