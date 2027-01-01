package net.fyoncle.citresewnfixes.mixin;

import java.util.HashMap;
import java.util.Map;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import net.fyoncle.citresewnfixes.compatibility.CITComponentCache;
import net.minecraft.component.ComponentType;

@Mixin(targets = "shcm.shsupercm.fabric.citresewn.cit.CITContext", remap = false)
public abstract class CITContextMixin implements CITComponentCache {
    @Unique
    private Map<ComponentType<?>, CachedComponent> citresewnfixes$componentCache;

    @Override
    public Map<ComponentType<?>, CachedComponent> citresewnfixes$getComponentCache() {
        if (citresewnfixes$componentCache == null) {
            citresewnfixes$componentCache = new HashMap<>();
        }
        return citresewnfixes$componentCache;
    }
}