package net.fyoncle.citresewnfixes.compatibility;

import java.util.Map;

import com.mojang.serialization.DataResult;

import net.minecraft.component.ComponentType;
import net.minecraft.nbt.NbtElement;

public interface CITComponentCache {
    Map<ComponentType<?>, CachedComponent> citresewnfixes$getComponentCache();

    record CachedComponent(Object value, DataResult<NbtElement> encoded) {
    }
}