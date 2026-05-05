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
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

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

        builder.addMix(Potions.NIGHT_VISION, Items.SPIDER_EYE, ModPotions.BLINDNESS);
        builder.addMix(ModPotions.BLINDNESS, Items.REDSTONE, ModPotions.LONG_BLINDNESS);

        builder.addMix(Potions.NIGHT_VISION, Items.SCULK, ModPotions.DARKNESS);
        builder.addMix(ModPotions.DARKNESS, Items.REDSTONE, ModPotions.LONG_DARKNESS);

        builder.addMix(Potions.AWKWARD, Items.RAW_IRON, ModPotions.RESISTANCE);
        builder.addMix(ModPotions.RESISTANCE, Items.REDSTONE, ModPotions.LONG_RESISTANCE);
        builder.addMix(ModPotions.RESISTANCE, Items.GLOWSTONE_DUST, ModPotions.STRONG_RESISTANCE);

        builder.addMix(Potions.AWKWARD, Items.GOLDEN_APPLE, ModPotions.ABSORPTION);
        builder.addMix(ModPotions.ABSORPTION, Items.REDSTONE, ModPotions.LONG_ABSORPTION);
        builder.addMix(ModPotions.ABSORPTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_ABSORPTION);

        builder.addMix(ModPotions.ABSORPTION, Items.GOLDEN_CARROT, ModPotions.HEALTH_BOOST);
        builder.addMix(ModPotions.HEALTH_BOOST, Items.REDSTONE, ModPotions.LONG_HEALTH_BOOST);
        builder.addMix(ModPotions.HEALTH_BOOST, Items.GLOWSTONE_DUST, ModPotions.STRONG_HEALTH_BOOST);

        builder.addMix(Potions.AWKWARD, Items.GLOW_BERRIES, ModPotions.GLOWING);
        builder.addMix(ModPotions.GLOWING, Items.REDSTONE, ModPotions.LONG_GLOWING);

        builder.addMix(Potions.AWKWARD, Items.APPLE, ModPotions.SATURATION);
        builder.addMix(ModPotions.SATURATION, Items.REDSTONE, ModPotions.LONG_SATURATION);
        builder.addMix(ModPotions.SATURATION, Items.GLOWSTONE_DUST, ModPotions.STRONG_SATURATION);

        builder.addMix(Potions.AWKWARD, Items.ROTTEN_FLESH, ModPotions.HUNGER);
        builder.addMix(ModPotions.HUNGER, Items.REDSTONE, ModPotions.LONG_HUNGER);
        builder.addMix(ModPotions.HUNGER, Items.GLOWSTONE_DUST, ModPotions.STRONG_HUNGER);

        builder.addMix(Potions.AWKWARD, Items.WITHER_ROSE, ModPotions.WITHER);
        builder.addMix(ModPotions.WITHER, Items.REDSTONE, ModPotions.LONG_WITHER);
        builder.addMix(ModPotions.WITHER, Items.GLOWSTONE_DUST, ModPotions.STRONG_WITHER);

        builder.addMix(ModPotions.SATURATION, Items.FERMENTED_SPIDER_EYE, ModPotions.NAUSEA);
        builder.addMix(ModPotions.NAUSEA, Items.REDSTONE, ModPotions.LONG_NAUSEA);


        builder.addMix(Potions.AWKWARD, Items.SLIME_BALL, ModPotions.STICKY);
        builder.addMix(ModPotions.STICKY, Items.REDSTONE, ModPotions.LONG_STICKY);

        builder.addMix(Potions.AWKWARD, Items.WIND_CHARGE, ModPotions.BIG);
        builder.addMix(ModPotions.BIG, Items.REDSTONE, ModPotions.LONG_BIG);

        builder.addMix(ModPotions.BIG, Items.GHAST_TEAR, ModPotions.SMALL);
        builder.addMix(ModPotions.SMALL, Items.REDSTONE, ModPotions.LONG_SMALL);
    }
}
