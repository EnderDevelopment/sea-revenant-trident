package com.example.tridentdrowned;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;

public class TridentDrownedMod implements ModInitializer {
    public static final String MOD_ID = "tridentdrowned";

    public static final EntityType<TridentDrownedEntity> TRIDENT_DROWNED =
            Registry.register(BuiltInRegistries.ENTITY_TYPE,
                    ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "trident_drowned")),
                    FabricEntityTypeBuilder.create(MobCategory.MONSTER, TridentDrownedEntity::new)
                            .dimensions(EntityDimensions.fixed(0.6F, 1.95F))
                            .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "trident_drowned"))));

    public static final Item TRIDENT_DROWNED_SPAWN_EGG = Registry.register(BuiltInRegistries.ITEM,
            ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "trident_drowned_spawn_egg")),
            new net.minecraft.world.item.SpawnEggItem(new Item.Properties()));

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(TRIDENT_DROWNED, TridentDrownedEntity.createAttributes());
    }
}
