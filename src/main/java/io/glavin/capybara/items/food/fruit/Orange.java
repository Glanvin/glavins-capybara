package io.glavin.capybara.items.food.fruit;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class Orange extends Item {
    public Orange(Properties properties) {
        super(properties.food(new FoodProperties.Builder()
                .nutrition(2)
                .saturationModifier(1.5f)
                .build()
        ));
    }
}
