package net.tetra.modify.core.mixins.client;

import net.minecraft.world.item.ItemStack;
import net.tetra.modify.client.TemporaryHoloItemGui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.HolosphereCraftState;
import se.mickelus.tetra.module.schematic.UpgradeSchematic;

@Mixin(value = HolosphereCraftState.class, remap = false)
public class HolosphereCraftStateMixin {
    @Shadow
    private String selectedItem;
    @Unique
    private HolosphereCraftState.ItemState tmc$temporary;

    @Inject(method = "openFromWorkbench", at = @At("HEAD"))
    private void tmc$open(String key, ItemStack stack, String slot, UpgradeSchematic schematic, CallbackInfo ci) {
        if (TemporaryHoloItemGui.KEY.equals(key)) {
            tmc$temporary = new HolosphereCraftState.ItemState(TemporaryHoloItemGui.createEntry(stack), stack);
        }
    }

    @Inject(method = "getSelectedItemState", at = @At("HEAD"), cancellable = true)
    private void tmc$getTemporary(CallbackInfoReturnable<HolosphereCraftState.ItemState> cir) {
        if (TemporaryHoloItemGui.KEY.equals(selectedItem)) {
            cir.setReturnValue(tmc$temporary);
        }
    }

    @Inject(method = "getSelectedItemName", at = @At("HEAD"), cancellable = true)
    private void tmc$getName(CallbackInfoReturnable<String> cir) {
        if (TemporaryHoloItemGui.KEY.equals(selectedItem)) {
            cir.setReturnValue(tmc$temporary.workingStack().getHoverName().getString());
        }
    }
}
