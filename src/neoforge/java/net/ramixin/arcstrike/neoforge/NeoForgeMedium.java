package net.ramixin.arcstrike.neoforge;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ramixin.arcstrike.commonapi.LoaderMedium;

import java.util.HashMap;
import java.util.function.Supplier;

public class NeoForgeMedium implements LoaderMedium {

    private final IEventBus bus;
    private final HashMap<Key, DeferredRegister<?>> deferredRegisters = new HashMap<>();

    public NeoForgeMedium(IEventBus bus) {
        this.bus = bus;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T, V extends T> Supplier<V> register(Registry<T> registry, Identifier identifier, Supplier<V> supplier) {
        DeferredRegister<T> deferredRegister = (DeferredRegister<T>) deferredRegisters.computeIfAbsent(new Key(registry, identifier.getNamespace()), key -> {
            DeferredRegister<?> reg = DeferredRegister.create(key.registry.key(), key.modId);
            reg.register(bus);
            return reg;
        });
        return deferredRegister.register(identifier.getPath(), supplier);
    }

    @Override
    public boolean isClient() {
        return FMLLoader.getCurrent().getDist() == Dist.CLIENT;
    }

    @Override
    public boolean isDevEnv() {
        return !FMLLoader.getCurrent().isProduction();
    }

    private record Key(Registry<?> registry, String modId) {

    }
}
