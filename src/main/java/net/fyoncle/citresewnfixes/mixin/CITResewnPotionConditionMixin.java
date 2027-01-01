package net.fyoncle.citresewnfixes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.fyoncle.citresewnfixes.CITResewnFixesConfig;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.util.Identifier;
import shcm.shsupercm.fabric.citresewn.cit.CITContext;

@Mixin(targets = "shcm.shsupercm.fabric.citresewn.defaults.cit.conditions.ConditionComponents", remap = false)
public abstract class CITResewnPotionConditionMixin {
    @Shadow
    private ComponentType<?> componentType;
    @Shadow
    private String componentMetadata;
    @Shadow
    private String matchValue;

    @Unique
    private Identifier citresewnfixes$exactPotionId;

    @Inject(method = "load", at = @At("RETURN"))
    private void citresewnfixes$preparePotionCondition(CallbackInfo ci) {
        citresewnfixes$exactPotionId = null;
        if (componentType == DataComponentTypes.POTION_CONTENTS
                && "potion".equals(componentMetadata)
                && matchValue.indexOf(':') > 0
                && !matchValue.startsWith("regex:")
                && !matchValue.startsWith("iregex:")
                && !matchValue.startsWith("pattern:")
                && !matchValue.startsWith("ipattern:")) {
            citresewnfixes$exactPotionId = Identifier.tryParse(matchValue);
        }
    }

    @Inject(method = "test", at = @At("HEAD"), cancellable = true)
    private void citresewnfixes$fastPotionCondition(CITContext context, CallbackInfoReturnable<Boolean> cir) {
        if (citresewnfixes$exactPotionId == null || !CITResewnFixesConfig.POTION_OPTIMIZATION) {
            return;
        }

        PotionContentsComponent contents = context.stack.get(DataComponentTypes.POTION_CONTENTS);
        if (contents == null || contents.potion().isEmpty()) {
            cir.setReturnValue(false);
            return;
        }

        var key = contents.potion().get().getKey();
        if (key.isPresent()) {
            cir.setReturnValue(citresewnfixes$exactPotionId.equals(key.get().getValue()));
        }
    }
}