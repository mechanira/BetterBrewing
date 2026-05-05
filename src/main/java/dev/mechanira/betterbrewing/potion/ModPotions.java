package dev.mechanira.betterbrewing.potion;

import dev.mechanira.betterbrewing.BetterBrewing;
import dev.mechanira.betterbrewing.effect.ModEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(BuiltInRegistries.POTION, "minecraft");

    public static final Holder<Potion> LEVITATION = POTIONS.register("levitation",
            () -> new Potion(new MobEffectInstance(MobEffects.LEVITATION, 1800))
    );
    public static final Holder<Potion> LONG_LEVITATION = POTIONS.register("long_levitation",
            () -> new Potion("levitation", new MobEffectInstance(MobEffects.LEVITATION, 3600))
    );
    public static final Holder<Potion> STRONG_LEVITATION = POTIONS.register("strong_levitation",
            () -> new Potion("levitation", new MobEffectInstance(MobEffects.LEVITATION, 900, 1))
    );
    public static final Holder<Potion> HASTE = POTIONS.register("haste",
            () -> new Potion(new MobEffectInstance(MobEffects.DIG_SPEED, 3600))
    );
    public static final Holder<Potion> LONG_HASTE = POTIONS.register("long_haste",
            () -> new Potion("haste", new MobEffectInstance(MobEffects.DIG_SPEED, 9600))
    );
    public static final Holder<Potion> STRONG_HASTE = POTIONS.register("strong_haste",
            () -> new Potion("haste", new MobEffectInstance(MobEffects.DIG_SPEED, 1800, 1))
    );
    public static final Holder<Potion> MINING_FATIGUE = POTIONS.register("mining_fatigue",
            () -> new Potion(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 1800))
    );
    public static final Holder<Potion> LONG_MINING_FATIGUE = POTIONS.register("long_mining_fatigue",
            () -> new Potion("mining_fatigue", new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 3600))
    );
    public static final Holder<Potion> STRONG_MINING_FATIGUE = POTIONS.register("strong_mining_fatigue",
            () -> new Potion("mining_fatigue", new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 900, 1))
    );
    public static final Holder<Potion> BLINDNESS = POTIONS.register("blindness",
            () -> new Potion(new MobEffectInstance(MobEffects.BLINDNESS, 1800))
    );
    public static final Holder<Potion> LONG_BLINDNESS = POTIONS.register("long_blindness",
            () -> new Potion("blindness", new MobEffectInstance(MobEffects.BLINDNESS, 3600))
    );
    public static final Holder<Potion> DARKNESS = POTIONS.register("darkness",
            () -> new Potion(new MobEffectInstance(MobEffects.DARKNESS, 1800))
    );
    public static final Holder<Potion> LONG_DARKNESS = POTIONS.register("long_darkness",
            () -> new Potion("darkness", new MobEffectInstance(MobEffects.DARKNESS, 3600))
    );
    public static final Holder<Potion> RESISTANCE = POTIONS.register("resistance",
            () -> new Potion(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 3600))
    );
    public static final Holder<Potion> LONG_RESISTANCE = POTIONS.register("long_resistance",
            () -> new Potion("resistance", new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9600))
    );
    public static final Holder<Potion> STRONG_RESISTANCE = POTIONS.register("strong_resistance",
            () -> new Potion("resistance", new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1800, 1))
    );
    public static final Holder<Potion> ABSORPTION = POTIONS.register("absorption",
            () -> new Potion(new MobEffectInstance(MobEffects.ABSORPTION, 3600))
    );
    public static final Holder<Potion> LONG_ABSORPTION = POTIONS.register("long_absorption",
            () -> new Potion("absorption", new MobEffectInstance(MobEffects.ABSORPTION, 9600))
    );
    public static final Holder<Potion> STRONG_ABSORPTION = POTIONS.register("strong_absorption",
            () -> new Potion("absorption", new MobEffectInstance(MobEffects.ABSORPTION, 1800, 1))
    );
    public static final Holder<Potion> HEALTH_BOOST = POTIONS.register("health_boost",
            () -> new Potion(new MobEffectInstance(MobEffects.HEALTH_BOOST, 3600))
    );
    public static final Holder<Potion> LONG_HEALTH_BOOST = POTIONS.register("long_health_boost",
            () -> new Potion("health_boost", new MobEffectInstance(MobEffects.HEALTH_BOOST, 9600))
    );
    public static final Holder<Potion> STRONG_HEALTH_BOOST = POTIONS.register("strong_health_boost",
            () -> new Potion("health_boost", new MobEffectInstance(MobEffects.HEALTH_BOOST, 6000, 1))
    );
    public static final Holder<Potion> GLOWING = POTIONS.register("glowing",
            () -> new Potion(new MobEffectInstance(MobEffects.GLOWING, 3600))
    );
    public static final Holder<Potion> LONG_GLOWING = POTIONS.register("long_glowing",
            () -> new Potion("glowing", new MobEffectInstance(MobEffects.GLOWING, 9600))
    );
    public static final Holder<Potion> SATURATION = POTIONS.register("saturation",
            () -> new Potion(new MobEffectInstance(MobEffects.SATURATION, 3600))
    );
    public static final Holder<Potion> LONG_SATURATION = POTIONS.register("long_saturation",
            () -> new Potion("saturation", new MobEffectInstance(MobEffects.SATURATION, 9600))
    );
    public static final Holder<Potion> STRONG_SATURATION = POTIONS.register("strong_saturation",
            () -> new Potion("saturation", new MobEffectInstance(MobEffects.SATURATION, 900, 1))
    );
    public static final Holder<Potion> HUNGER = POTIONS.register("hunger",
            () -> new Potion(new MobEffectInstance(MobEffects.HUNGER, 1800))
    );
    public static final Holder<Potion> LONG_HUNGER = POTIONS.register("long_hunger",
            () -> new Potion("hunger", new MobEffectInstance(MobEffects.HUNGER, 3600))
    );
    public static final Holder<Potion> STRONG_HUNGER = POTIONS.register("strong_hunger",
            () -> new Potion("hunger", new MobEffectInstance(MobEffects.HUNGER, 900, 1))
    );
    public static final Holder<Potion> WITHER = POTIONS.register("wither",
            () -> new Potion(new MobEffectInstance(MobEffects.WITHER, 1800))
    );
    public static final Holder<Potion> LONG_WITHER = POTIONS.register("long_wither",
            () -> new Potion("wither", new MobEffectInstance(MobEffects.WITHER, 3600))
    );
    public static final Holder<Potion> STRONG_WITHER = POTIONS.register("strong_wither",
            () -> new Potion("wither", new MobEffectInstance(MobEffects.WITHER, 900, 1))
    );
    public static final Holder<Potion> NAUSEA = POTIONS.register("nausea",
            () -> new Potion(new MobEffectInstance(MobEffects.CONFUSION, 1800))
    );
    public static final Holder<Potion> LONG_NAUSEA = POTIONS.register("long_nausea",
            () -> new Potion("nausea", new MobEffectInstance(MobEffects.CONFUSION, 3600))
    );

    public static final Holder<Potion> STICKY = POTIONS.register("sticky",
            () -> new Potion(new MobEffectInstance(ModEffects.STICKY, 3600))
    );
    public static final Holder<Potion> LONG_STICKY = POTIONS.register("long_sticky",
            () -> new Potion("sticky", new MobEffectInstance(ModEffects.STICKY, 9600))
    );
    public static final Holder<Potion> BIG = POTIONS.register("big",
            () -> new Potion(new MobEffectInstance(ModEffects.BIG, 3600))
    );
    public static final Holder<Potion> LONG_BIG = POTIONS.register("long_big",
            () -> new Potion("big", new MobEffectInstance(ModEffects.BIG, 9600))
    );
    public static final Holder<Potion> SMALL = POTIONS.register("small",
            () -> new Potion(new MobEffectInstance(ModEffects.SMALL, 3600))
    );
    public static final Holder<Potion> LONG_SMALL = POTIONS.register("long_small",
            () -> new Potion("small", new MobEffectInstance(ModEffects.SMALL, 9600))
    );


    public static void register(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}
