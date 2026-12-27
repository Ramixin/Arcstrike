package net.ramixin.arcstrike.commonapi;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public interface LoaderMedium {

    <T, V extends T> Supplier<V> register(Registry<T> registry, Identifier identifier, Supplier<V> supplier);

    boolean isClient();

    boolean isDevEnv();

}
