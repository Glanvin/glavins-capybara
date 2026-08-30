package io.glavin.capybara.items;

import io.glavin.capybara.GlavinsCapybara;
import io.glavin.capybara.items.food.fruit.BlueBerry;
import io.glavin.capybara.items.food.fruit.Orange;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static final Item BLUE_BERRY = register("blue_berry", BlueBerry::new, new Item.Properties());
    public static final Item ORANGE = register("orange", Orange::new, new Item.Properties());

    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GlavinsCapybara.MOD_ID, name));

        T item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void initialize() {
        GlavinsCapybara.LOGGER.info("Registering Items");
        CreativeModeTabEvents
                .modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> {
                });
        CreativeModeTabEvents
                .modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> {
                    creativeTab.accept(ModItems.BLUE_BERRY);
                    creativeTab.accept(ModItems.ORANGE);
                });
    }
}
