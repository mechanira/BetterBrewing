package dev.mechanira.betterbrewing.effect;

import dev.mechanira.betterbrewing.BetterBrewing;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, "minecraft");

    public static final Holder<MobEffect> STICKY = MOB_EFFECTS.register("sticky",
            () -> new StickyEffect(MobEffectCategory.NEUTRAL, 0x36ebab)
                    .addAttributeModifier(Attributes.MOVEMENT_SPEED,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "sticky"), -0.25f,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> BIG = MOB_EFFECTS.register("big",
            () -> new BigEffect(MobEffectCategory.NEUTRAL, 0x91D031)
                    .addAttributeModifier(Attributes.SCALE,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "big"), 1.0,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(Attributes.STEP_HEIGHT,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "big"), 1.0,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(Attributes.BLOCK_INTERACTION_RANGE,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "big"), 1.0,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(Attributes.ENTITY_INTERACTION_RANGE,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "big"), 1.0,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> SMALL = MOB_EFFECTS.register("small",
            () -> new BigEffect(MobEffectCategory.NEUTRAL, 0xD031C9)
                    .addAttributeModifier(Attributes.SCALE,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "big"), -0.5,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(Attributes.STEP_HEIGHT,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "big"), -0.5,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(Attributes.BLOCK_INTERACTION_RANGE,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "big"), -0.5,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(Attributes.ENTITY_INTERACTION_RANGE,
                            ResourceLocation.fromNamespaceAndPath("minecraft", "big"), -0.5,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
