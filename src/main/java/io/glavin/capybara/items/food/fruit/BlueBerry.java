package io.glavin.capybara.items.food.fruit;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class BlueBerry extends Item {

    public BlueBerry(Properties properties) {
        super(properties.food(new FoodProperties.Builder()
                .nutrition(3)
                .saturationModifier(1.2f)
                .build()
        ));
    }
}
