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

    /*
    public static final Holder<Potion> NIGHT_VISION = POTIONS.register("night_vision",
            () -> new Potion(new MobEffectInstance(MobEffects.NIGHT_VISION, 12000))
    );
    public static final Holder<Potion> LONG_NIGHT_VISION = POTIONS.register("long_night_vision",
            () -> new Potion("night_vision", new MobEffectInstance(MobEffects.NIGHT_VISION, 24000))
    );
    public static final Holder<Potion> INVISIBILITY = POTIONS.register("invisibility",
            () -> new Potion(new MobEffectInstance(MobEffects.INVISIBILITY, 12000))
    );
    public static final Holder<Potion> LONG_INVISIBILITY = POTIONS.register("long_invisibility",
            () -> new Potion("invisibility", new MobEffectInstance(MobEffects.INVISIBILITY, 24000))
    );
    public static final Holder<Potion> LEAPING = POTIONS.register("leaping",
            () -> new Potion(new MobEffectInstance(MobEffects.JUMP, 12000))
    );
    public static final Holder<Potion> LONG_LEAPING = POTIONS.register("long_leaping",
            () -> new Potion("leaping", new MobEffectInstance(MobEffects.JUMP, 24000))
    );
    public static final Holder<Potion> STRONG_LEAPING = POTIONS.register("strong_leaping",
            () -> new Potion("leaping", new MobEffectInstance(MobEffects.JUMP, 6000, 1))
    );
    public static final Holder<Potion> FIRE_RESISTANCE = POTIONS.register("fire_resistance",
            () -> new Potion(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 12000))
    );
    public static final Holder<Potion> LONG_FIRE_RESISTANCE = POTIONS.register("long_fire_resistance",
            () -> new Potion("fire_resistance", new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 24000))
    );
    public static final Holder<Potion> SWIFTNESS = POTIONS.register("swiftness",
            () -> new Potion(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 12000))
    );
    public static final Holder<Potion> LONG_SWIFTNESS = POTIONS.register("long_swiftness",
            () -> new Potion("swiftness", new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 24000))
    );
    public static final Holder<Potion> STRONG_SWIFTNESS = POTIONS.register("strong_swiftness",
            () -> new Potion("swiftness", new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6000, 1))
    );
    public static final Holder<Potion> SLOWNESS = POTIONS.register("slowness",
            () -> new Potion(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 6000))
    );
    public static final Holder<Potion> LONG_SLOWNESS = POTIONS.register("long_slowness",
            () -> new Potion("slowness", new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 12000))
    );
    public static final Holder<Potion> STRONG_SLOWNESS = POTIONS.register("strong_slowness",
            () -> new Potion("slowness", new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1500, 3))
    );
    public static final Holder<Potion> TURTLE_MASTER = POTIONS.register("turtle_master",
            () -> new Potion("turtle_master", new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1200, 3),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 400, 2))
    );
    public static final Holder<Potion> LONG_TURTLE_MASTER = POTIONS.register("long_turtle_master",
            () -> new Potion("turtle_master", new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 2400, 3),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2400, 2))
    );
    public static final Holder<Potion> STRONG_TURTLE_MASTER = POTIONS.register("strong_turtle_master",
            () -> new Potion("turtle_master", new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600, 5),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 3))
    );
    public static final Holder<Potion> WATER_BREATHING = POTIONS.register("water_breathing",
            () -> new Potion(new MobEffectInstance(MobEffects.WATER_BREATHING, 12000))
    );
    public static final Holder<Potion> LONG_WATER_BREATHING = POTIONS.register("long_water_breathing",
            () -> new Potion("water_breathing", new MobEffectInstance(MobEffects.WATER_BREATHING, 24000))
    );
    public static final Holder<Potion> HEALING = POTIONS.register("healing",
            () -> new Potion(new MobEffectInstance(MobEffects.HEAL, 1)));
    public static final Holder<Potion> STRONG_HEALING = POTIONS.register("strong_healing",
            () -> new Potion("healing", new MobEffectInstance(MobEffects.HEAL, 1, 1))
    );
    public static final Holder<Potion> HARMING = POTIONS.register("harming",
            () -> new Potion(new MobEffectInstance(MobEffects.HARM, 1))
    );
    public static final Holder<Potion> STRONG_HARMING = POTIONS.register("strong_harming",
            () -> new Potion("harming", new MobEffectInstance(MobEffects.HARM, 1, 1))
    );
    public static final Holder<Potion> POISON = POTIONS.register("poison",
            () -> new Potion(new MobEffectInstance(MobEffects.POISON, 1800))
    );
    public static final Holder<Potion> LONG_POISON = POTIONS.register("long_poison",
            () -> new Potion("poison", new MobEffectInstance(MobEffects.POISON, 3600))
    );
    public static final Holder<Potion> STRONG_POISON = POTIONS.register("strong_poison",
            () -> new Potion("poison", new MobEffectInstance(MobEffects.POISON, 900, 1))
    );
    public static final Holder<Potion> REGENERATION = POTIONS.register("regeneration",
            () -> new Potion(new MobEffectInstance(MobEffects.REGENERATION, 1800))
    );
    public static final Holder<Potion> LONG_REGENERATION = POTIONS.register("long_regeneration",
            () -> new Potion("regeneration", new MobEffectInstance(MobEffects.REGENERATION, 3600))
    );
    public static final Holder<Potion> STRONG_REGENERATION = POTIONS.register("strong_regeneration",
            () -> new Potion("regeneration", new MobEffectInstance(MobEffects.REGENERATION, 900, 1))
    );
    public static final Holder<Potion> STRENGTH = POTIONS.register("strength",
            () -> new Potion(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 12000))
    );
    public static final Holder<Potion> LONG_STRENGTH = POTIONS.register("long_strength",
            () -> new Potion("strength", new MobEffectInstance(MobEffects.DAMAGE_BOOST, 24000))
    );
    public static final Holder<Potion> STRONG_STRENGTH = POTIONS.register("strong_strength",
            () -> new Potion("strength", new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 1))
    );
    public static final Holder<Potion> WEAKNESS = POTIONS.register("weakness",
            () -> new Potion(new MobEffectInstance(MobEffects.WEAKNESS, 6000))
    );
    public static final Holder<Potion> LONG_WEAKNESS = POTIONS.register("long_weakness",
            () -> new Potion("weakness", new MobEffectInstance(MobEffects.WEAKNESS, 12000))
    );
    public static final Holder<Potion> LUCK = POTIONS.register("luck",
            () -> new Potion(new MobEffectInstance(MobEffects.LUCK, 12000))
    );
    public static final Holder<Potion> LONG_LUCK = POTIONS.register("long_luck",
            () -> new Potion("luck", new MobEffectInstance(MobEffects.LUCK, 24000))
    );
    public static final Holder<Potion> STRONG_LUCK = POTIONS.register("strong_luck",
            () -> new Potion("luck", new MobEffectInstance(MobEffects.LUCK, 6000, 1))
    );
    public static final Holder<Potion> BAD_LUCK = POTIONS.register("bad_luck",
            () -> new Potion(new MobEffectInstance(MobEffects.UNLUCK, 6000))
    );
    public static final Holder<Potion> LONG_BAD_LUCK = POTIONS.register("long_bad_luck",
            () -> new Potion("bad_luck", new MobEffectInstance(MobEffects.UNLUCK, 12000))
    );
    public static final Holder<Potion> STRONG_BAD_LUCK = POTIONS.register("strong_bad_luck",
            () -> new Potion("bad_luck", new MobEffectInstance(MobEffects.UNLUCK, 3000))
    );
    public static final Holder<Potion> SLOW_FALLING = POTIONS.register("slow_falling",
            () -> new Potion(new MobEffectInstance(MobEffects.SLOW_FALLING, 6000))
    );
    public static final Holder<Potion> LONG_SLOW_FALLING = POTIONS.register("long_slow_falling",
            () -> new Potion("slow_falling", new MobEffectInstance(MobEffects.SLOW_FALLING, 12000))
    );
    public static final Holder<Potion> WIND_CHARGED = POTIONS.register("wind_charged",
            () -> new Potion("wind_charged", new MobEffectInstance(MobEffects.WIND_CHARGED, 12000))
    );
    public static final Holder<Potion> WEAVING = POTIONS.register("weaving",
            () -> new Potion("weaving", new MobEffectInstance(MobEffects.WEAVING, 12000))
    );
    public static final Holder<Potion> OOZING = POTIONS.register("oozing",
            () -> new Potion("oozing", new MobEffectInstance(MobEffects.OOZING, 12000))
    );
    public static final Holder<Potion> INFESTED = POTIONS.register("infested",
            () -> new Potion("infested", new MobEffectInstance(MobEffects.INFESTED, 12000))
    );
    */

    public static final Holder<Potion> LEVITATION = POTIONS.register("levitation",
            () -> new Potion(new MobEffectInstance(MobEffects.LEVITATION, 1200))
    );
    public static final Holder<Potion> LONG_LEVITATION = POTIONS.register("long_levitation",
            () -> new Potion("levitation", new MobEffectInstance(MobEffects.LEVITATION, 2400))
    );
    public static final Holder<Potion> STRONG_LEVITATION = POTIONS.register("strong_levitation",
            () -> new Potion("levitation", new MobEffectInstance(MobEffects.LEVITATION, 600, 1))
    );
    public static final Holder<Potion> HASTE = POTIONS.register("haste",
            () -> new Potion(new MobEffectInstance(MobEffects.DIG_SPEED, 12000))
    );
    public static final Holder<Potion> LONG_HASTE = POTIONS.register("long_haste",
            () -> new Potion("haste", new MobEffectInstance(MobEffects.DIG_SPEED, 24000))
    );
    public static final Holder<Potion> STRONG_HASTE = POTIONS.register("strong_haste",
            () -> new Potion("haste", new MobEffectInstance(MobEffects.DIG_SPEED, 6000, 1))
    );
    public static final Holder<Potion> MINING_FATIGUE = POTIONS.register("mining_fatigue",
            () -> new Potion(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 6000))
    );
    public static final Holder<Potion> LONG_MINING_FATIGUE = POTIONS.register("long_mining_fatigue",
            () -> new Potion("mining_fatigue", new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 12000))
    );
    public static final Holder<Potion> STRONG_MINING_FATIGUE = POTIONS.register("strong_mining_fatigue",
            () -> new Potion("mining_fatigue", new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 3000, 1))
    );
    public static final Holder<Potion> BLINDNESS = POTIONS.register("blindness",
            () -> new Potion(new MobEffectInstance(MobEffects.BLINDNESS, 6000))
    );
    public static final Holder<Potion> LONG_BLINDNESS = POTIONS.register("long_blindness",
            () -> new Potion("blindness", new MobEffectInstance(MobEffects.BLINDNESS, 12000))
    );
    public static final Holder<Potion> DARKNESS = POTIONS.register("darkness",
            () -> new Potion(new MobEffectInstance(MobEffects.DARKNESS, 6000))
    );
    public static final Holder<Potion> LONG_DARKNESS = POTIONS.register("long_darkness",
            () -> new Potion("darkness", new MobEffectInstance(MobEffects.DARKNESS, 12000))
    );
    public static final Holder<Potion> RESISTANCE = POTIONS.register("resistance",
            () -> new Potion(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 12000))
    );
    public static final Holder<Potion> LONG_RESISTANCE = POTIONS.register("long_resistance",
            () -> new Potion("resistance", new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 24000))
    );
    public static final Holder<Potion> STRONG_RESISTANCE = POTIONS.register("strong_resistance",
            () -> new Potion("resistance", new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 6000, 1))
    );
    public static final Holder<Potion> ABSORPTION = POTIONS.register("absorption",
            () -> new Potion(new MobEffectInstance(MobEffects.ABSORPTION, 12000))
    );
    public static final Holder<Potion> LONG_ABSORPTION = POTIONS.register("long_absorption",
            () -> new Potion("absorption", new MobEffectInstance(MobEffects.ABSORPTION, 24000))
    );
    public static final Holder<Potion> STRONG_ABSORPTION = POTIONS.register("strong_absorption",
            () -> new Potion("absorption", new MobEffectInstance(MobEffects.ABSORPTION, 6000, 1))
    );
    public static final Holder<Potion> HEALTH_BOOST = POTIONS.register("health_boost",
            () -> new Potion(new MobEffectInstance(MobEffects.HEALTH_BOOST, 12000))
    );
    public static final Holder<Potion> LONG_HEALTH_BOOST = POTIONS.register("long_health_boost",
            () -> new Potion("health_boost", new MobEffectInstance(MobEffects.HEALTH_BOOST, 24000))
    );
    public static final Holder<Potion> STRONG_HEALTH_BOOST = POTIONS.register("strong_health_boost",
            () -> new Potion("health_boost", new MobEffectInstance(MobEffects.HEALTH_BOOST, 6000, 1))
    );
    public static final Holder<Potion> GLOWING = POTIONS.register("glowing",
            () -> new Potion(new MobEffectInstance(MobEffects.GLOWING, 12000))
    );
    public static final Holder<Potion> LONG_GLOWING = POTIONS.register("long_glowing",
            () -> new Potion("glowing", new MobEffectInstance(MobEffects.GLOWING, 24000))
    );
    public static final Holder<Potion> SATURATION = POTIONS.register("saturation",
            () -> new Potion(new MobEffectInstance(MobEffects.SATURATION, 12000))
    );
    public static final Holder<Potion> LONG_SATURATION = POTIONS.register("long_saturation",
            () -> new Potion("saturation", new MobEffectInstance(MobEffects.SATURATION, 24000))
    );
    public static final Holder<Potion> STRONG_SATURATION = POTIONS.register("strong_saturation",
            () -> new Potion("saturation", new MobEffectInstance(MobEffects.SATURATION, 6000, 1))
    );
    public static final Holder<Potion> HUNGER = POTIONS.register("hunger",
            () -> new Potion(new MobEffectInstance(MobEffects.HUNGER, 6000))
    );
    public static final Holder<Potion> LONG_HUNGER = POTIONS.register("long_hunger",
            () -> new Potion("hunger", new MobEffectInstance(MobEffects.HUNGER, 12000))
    );
    public static final Holder<Potion> STRONG_HUNGER = POTIONS.register("strong_hunger",
            () -> new Potion("hunger", new MobEffectInstance(MobEffects.HUNGER, 3000, 1))
    );
    public static final Holder<Potion> WITHER = POTIONS.register("wither",
            () -> new Potion(new MobEffectInstance(MobEffects.WITHER, 6000))
    );
    public static final Holder<Potion> LONG_WITHER = POTIONS.register("long_wither",
            () -> new Potion("wither", new MobEffectInstance(MobEffects.WITHER, 12000))
    );
    public static final Holder<Potion> STRONG_WITHER = POTIONS.register("strong_wither",
            () -> new Potion("wither", new MobEffectInstance(MobEffects.WITHER, 3000, 1))
    );
    public static final Holder<Potion> NAUSEA = POTIONS.register("nausea",
            () -> new Potion(new MobEffectInstance(MobEffects.CONFUSION, 6000))
    );
    public static final Holder<Potion> LONG_NAUSEA = POTIONS.register("long_nausea",
            () -> new Potion("nausea", new MobEffectInstance(MobEffects.CONFUSION, 12000))
    );

    public static final Holder<Potion> STICKY = POTIONS.register("sticky",
            () -> new Potion(new MobEffectInstance(ModEffects.STICKY, 12000))
    );
    public static final Holder<Potion> LONG_STICKY = POTIONS.register("long_sticky",
            () -> new Potion("sticky", new MobEffectInstance(ModEffects.STICKY, 24000))
    );
    public static final Holder<Potion> BIG = POTIONS.register("big",
            () -> new Potion(new MobEffectInstance(ModEffects.BIG, 12000))
    );
    public static final Holder<Potion> LONG_BIG = POTIONS.register("long_big",
            () -> new Potion("big", new MobEffectInstance(ModEffects.BIG, 24000))
    );
    public static final Holder<Potion> SMALL = POTIONS.register("small",
            () -> new Potion(new MobEffectInstance(ModEffects.SMALL, 12000))
    );
    public static final Holder<Potion> LONG_SMALL = POTIONS.register("long_small",
            () -> new Potion("small", new MobEffectInstance(ModEffects.SMALL, 24000))
    );


    public static void register(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}
