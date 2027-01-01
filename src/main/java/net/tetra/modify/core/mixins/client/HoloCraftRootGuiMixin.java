package net.tetra.modify.core.mixins.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.tetra.modify.client.TemporaryHoloItemGui;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import se.mickelus.mutil.gui.GuiAttachment;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.HoloCraftRootGui;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.HolosphereCraftState;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.item.HoloItemsGui;

@Mixin(value = HoloCraftRootGui.class, remap = false)
public class HoloCraftRootGuiMixin {
    @Shadow @Final
    private HolosphereCraftState state;
    @Shadow @Final
    private HoloItemsGui itemsView;

    //未登记的物品也要经过工作台的槽位和图纸导航
    @ModifyExpressionValue(method = "openFromWorkbench", at = @At(value = "INVOKE", target = "Ljava/util/Optional;orElse(Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object tmc$temporaryKey(Object key) {
        return key == null ? TemporaryHoloItemGui.KEY : key;
    }

    @ModifyArg(method = "openFromWorkbench", at = @At(value = "INVOKE", target = "Lse/mickelus/tetra/items/modular/impl/holo/gui/craft/HoloCraftRootGui;onItemSelect(Ljava/lang/String;)V", ordinal = 0))
    private String tmc$selectTemporary(String key) {
        return TemporaryHoloItemGui.KEY.equals(state.getSelectedItem()) ? TemporaryHoloItemGui.KEY : key;
    }

    @Inject(method = "onNavigationChanged", at = @At(value = "INVOKE", target = "Lse/mickelus/tetra/items/modular/impl/holo/gui/craft/item/HoloItemsGui;changeItem(Ljava/lang/String;)V", shift = At.Shift.AFTER))
    private void addTemporary(CallbackInfo ci) {
        if (TemporaryHoloItemGui.KEY.equals(state.getSelectedItem())) {
            var selected = state.getSelectedItemState();
            var temporary = new TemporaryHoloItemGui(selected.itemData().getAsModularItem(), selected.workingStack(),
                    () -> state.onItemSelect(TemporaryHoloItemGui.KEY), state::onSlotSelect);
            temporary.setAttachment(GuiAttachment.topCenter);
            itemsView.addChild(temporary);
            temporary.onItemSelected(TemporaryHoloItemGui.KEY);
        }
    }
}
