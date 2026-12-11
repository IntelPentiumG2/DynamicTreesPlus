package com.dtteam.dynamictreesplus.items;

import com.dtteam.dynamictrees.item.Seed;
import com.dtteam.dynamictrees.tree.species.Species;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class FoodSeed extends Seed {

    public static final FoodProperties SAGUARO_FRUIT = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2F).build();

    public FoodSeed(Identifier id, Species species) {
        super(species, new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .food(SAGUARO_FRUIT));
    }

    /**NeoForge Override*/ @SuppressWarnings("unused")
    public boolean canBeHurtBy(ItemStack stack, DamageSource source) {
        // Cactus never hurts the fruit. Not stack.canBeHurtBy(source): on NeoForge that calls this method again
        // (endless recursion, StackOverflowError on the first tick of a dropped fruit); the stack checks the rest itself.
        return !source.is(DamageTypes.CACTUS);
    }

}
