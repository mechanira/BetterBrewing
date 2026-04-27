package dev.mechanira.betterbrewing.event;

import dev.mechanira.betterbrewing.BetterBrewing;
import dev.mechanira.betterbrewing.potion.ModPotions;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;

@EventBusSubscriber(modid = BetterBrewing.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent event) {
        PotionBrewing.Builder builder = event.getBuilder();

        builder.addMix(Potions.SLOW_FALLING, Items.SHULKER_SHELL, ModPotions.LEVITATION);
        builder.addMix(ModPotions.LEVITATION, Items.REDSTONE, ModPotions.LONG_LEVITATION);
        builder.addMix(ModPotions.LEVITATION, Items.GLOWSTONE_DUST, ModPotions.STRONG_LEVITATION);

        builder.addMix(Potions.AWKWARD, Items.AMETHYST_SHARD, ModPotions.HASTE);
        builder.addMix(ModPotions.HASTE, Items.REDSTONE, ModPotions.LONG_HASTE);
        builder.addMix(ModPotions.HASTE, Items.GLOWSTONE_DUST, ModPotions.STRONG_HASTE);

        builder.addMix(ModPotions.HASTE, Items.FERMENTED_SPIDER_EYE, ModPotions.MINING_FATIGUE);
        builder.addMix(ModPotions.MINING_FATIGUE, Items.REDSTONE, ModPotions.LONG_MINING_FATIGUE);
        builder.addMix(ModPotions.MINING_FATIGUE, Items.GLOWSTONE_DUST, ModPotions.STRONG_MINING_FATIGUE);

        builder.addMix(Potions.INVISIBILITY, Items.FERMENTED_SPIDER_EYE, ModPotions.BLINDNESS);
        builder.addMix(ModPotions.BLINDNESS, Items.REDSTONE, ModPotions.LONG_BLINDNESS);

        builder.addMix(Potions.AWKWARD, Items.GOLDEN_APPLE, ModPotions.ABSORPTION);
        builder.addMix(ModPotions.ABSORPTION, Items.REDSTONE, ModPotions.LONG_ABSORPTION);
        builder.addMix(ModPotions.ABSORPTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_ABSORPTION);
    }
}
