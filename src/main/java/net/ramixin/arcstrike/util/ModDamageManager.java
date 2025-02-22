package net.ramixin.arcstrike.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.ramixin.arcstrike.Arcstrike;
import org.jetbrains.annotations.Nullable;

public class ModDamageManager {

    public static final RegistryKey<DamageType> SLICE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Arcstrike.id("slice"));

    public static DamageSource slice(DamageSources sources, Entity source, @Nullable Entity attacker) {
        return sources.create(SLICE, source, attacker);
    }
}
