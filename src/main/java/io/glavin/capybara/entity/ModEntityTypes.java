package io.glavin.capybara.entity;

import io.glavin.capybara.GlavinsCapybara;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntityTypes {

    public static final EntityType<Capybara> CAPYBARA = register(
            "capybara",
            EntityType.Builder.<Capybara>of(Capybara::new, MobCategory.MISC)
                    .sized(0.7f, 1f)
    );

    public static  <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> resourceKey = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(GlavinsCapybara.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, resourceKey, builder.build(resourceKey));
    }

    public static void registerEntityType() {
        GlavinsCapybara.LOGGER.info("Registering EntityTypes for " + GlavinsCapybara.MOD_ID);

    }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(CAPYBARA, Capybara.createMobAttributes());
    }
}
