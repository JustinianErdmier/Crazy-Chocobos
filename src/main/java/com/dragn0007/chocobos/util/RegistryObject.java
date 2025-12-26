package com.dragn0007.chocobos.util;

import java.util.function.Supplier;

public record RegistryObject<T>(T get) implements Supplier<T> {
}
