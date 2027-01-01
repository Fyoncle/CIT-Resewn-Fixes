package net.fyoncle.citresewnfixes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.fyoncle.citresewnfixes.CITResewnFixesConfig;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.text.MutableText;

@Mixin(targets = "shcm.shsupercm.fabric.citresewn.defaults.cit.conditions.ConditionNBT", remap = false)
public abstract class CITResewnJsonOptimizationMixin {
    @WrapOperation(method = "testString", remap = false, at = @At(value = "INVOKE", target = "Lnet/minecraft/text/Text$Serialization;fromJson(Ljava/lang/String;Lnet/minecraft/registry/RegistryWrapper$WrapperLookup;)Lnet/minecraft/text/MutableText;", remap = true))
    private MutableText citresewnfixes$skipInvalidJson(String json, RegistryWrapper.WrapperLookup registries,
            Operation<MutableText> original) {
        if (!CITResewnFixesConfig.JSON_OPTIMIZATION) {
            return original.call(json, registries);
        }

        if (json.isEmpty()) {
            return null;
        }

        char first = json.charAt(0);
        if (Character.isWhitespace(first)
                || Character.isWhitespace(json.charAt(json.length() - 1))
                || first == '{' || first == '[' || first == '"' || first == '\''
                || first == '/' || first == '#' || first == '\uFEFF'
                || first == '-' || (first >= '0' && first <= '9')
                || json.startsWith("true") || json.startsWith("false") || json.startsWith("null")) {
            return original.call(json, registries);
        }

        return null;
    }
}