package net.fyoncle.citresewnfixes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;

import net.fyoncle.citresewnfixes.CITResewnFixesConfig;
import net.fyoncle.citresewnfixes.compatibility.CITComponentCache;
import net.fyoncle.citresewnfixes.compatibility.CITComponentCache.CachedComponent;
import net.minecraft.component.ComponentType;
import net.minecraft.nbt.NbtElement;
import shcm.shsupercm.fabric.citresewn.cit.CITContext;

@Mixin(targets = "shcm.shsupercm.fabric.citresewn.defaults.cit.conditions.ConditionComponents", remap = false)
public abstract class CITComponentCacheMixin {
    @Shadow
    private ComponentType<?> componentType;

    @WrapOperation(method = "test", at = @At(value = "INVOKE", target = "Lcom/mojang/serialization/Codec;encodeStart(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;"))
    private DataResult<NbtElement> citresewnfixes$cacheComponent(Codec<?> codec, DynamicOps<NbtElement> ops,
            Object component, Operation<DataResult<NbtElement>> original, CITContext context) {
        if (!CITResewnFixesConfig.COMPONENT_CACHE) {
            return original.call(codec, ops, component);
        }

        var cache = ((CITComponentCache) context).citresewnfixes$getComponentCache();
        var cached = cache.get(componentType);
        if (cached != null && cached.value() == component) {
            return cached.encoded();
        }

        var result = original.call(codec, ops, component);
        if (result.result().isPresent()) {
            cache.put(componentType, new CachedComponent(component, result));
        }
        return result;
    }
}