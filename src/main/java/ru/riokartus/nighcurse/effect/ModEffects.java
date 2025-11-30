package ru.riokartus.nighcurse.effect;

import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import ru.riokartus.nighcurse.NighCurse;
import ru.riokartus.nighcurse.effect.custom.Dark;
import ru.riokartus.nighcurse.effect.custom.SunLight;

public class ModEffects {
    public static final RegistryEntry<StatusEffect> SUN = registerStatusEffect("sun",
            new SunLight(StatusEffectCategory.BENEFICIAL, 0x36ebab)
                    .addAttributeModifier(EntityAttributes.MOVEMENT_SPEED,
                            Identifier.of(NighCurse.MOD_ID, "sun"), -0.25f,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final RegistryEntry<StatusEffect> DARK = registerStatusEffect("dark",
            new Dark(StatusEffectCategory.NEUTRAL, 0x36ebab)
                    .addAttributeModifier(EntityAttributes.MOVEMENT_SPEED,
                            Identifier.of(NighCurse.MOD_ID, "dark"), -0.25f,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));


    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(NighCurse.MOD_ID, name), statusEffect);
    }

    public static void registerEffects() {
        NighCurse.LOGGER.info("Registering Mod Effects for " + NighCurse.MOD_ID);
    }
}