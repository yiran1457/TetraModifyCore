package net.tetra.modify.core.mixins.client;

import net.tetra.modify.client.TemporaryHoloItemGui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import se.mickelus.mutil.gui.GuiElement;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.item.HoloItemsGui;

@Mixin(value = HoloItemsGui.class, remap = false)
public class HoloItemsGuiMixin extends GuiElement {
    public HoloItemsGuiMixin(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    //清除缓存
    @Inject(method = "changeItem", at = @At("HEAD"))
    private void clearTemporary(String item, CallbackInfo ci) {
        elements.removeIf(guiElement -> guiElement instanceof TemporaryHoloItemGui);
    }
}
