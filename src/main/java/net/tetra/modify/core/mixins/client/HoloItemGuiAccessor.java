package net.tetra.modify.core.mixins.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import se.mickelus.mutil.gui.GuiTexture;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.item.HoloItemGui;

@Mixin(value = HoloItemGui.class, remap = false)
public interface HoloItemGuiAccessor {
    @Accessor("icon")
    GuiTexture tmc$getIcon();
}
