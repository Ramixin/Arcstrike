package net.ramixin.arcstrike.fabric;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.ramixin.arcstrike.commonapi.LoaderMedium;

import java.util.function.Supplier;

public class FabricMedium implements LoaderMedium {

    @Override
    public <T, V extends T> Supplier<V> register(Registry<T> registry, Identifier identifier, Supplier<V> supplier) {
        V realValue = supplier.get();
        Registry.register(registry, identifier, realValue);
        return () -> realValue;
    }

    @Override
    public boolean isClient() {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
    }

    @Override
    public boolean isDevEnv() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }
}
