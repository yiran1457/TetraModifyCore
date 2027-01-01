package net.tetra.modify.client;

import net.minecraft.world.item.ItemStack;
import net.tetra.modify.core.mixins.client.HoloItemGuiAccessor;
import se.mickelus.mutil.gui.GuiAttachment;
import se.mickelus.mutil.gui.GuiElement;
import se.mickelus.mutil.gui.GuiStringOutline;
import se.mickelus.mutil.gui.GuiTexture;
import se.mickelus.tetra.gui.GuiTextures;
import se.mickelus.tetra.items.modular.IModularItem;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.HolosphereEntryData;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.item.HoloItemGui;
import se.mickelus.tetra.module.data.GlyphData;

import java.util.function.Consumer;

public class TemporaryHoloItemGui extends HoloItemGui {
    public static final String KEY = "tetra_modify_core:temporary";

    public TemporaryHoloItemGui(IModularItem item, ItemStack stack, Runnable onSelect, Consumer<String> onSlotSelect) {
        super(0, 0, createEntry(stack), onSelect, onSlotSelect);
        elements.remove(((HoloItemGuiAccessor) this).tmc$getIcon());
        var name = new GuiStringOutline(0, -30, stack.getHoverName().getString());
        name.setAttachment(GuiAttachment.middleCenter);
        this.addChild(name);
        GuiElement z;
        z = new GuiTexture(0, 0, 16, 16, 256 - 14, 0, GuiTextures.toolActions);
        z.setAttachment(GuiAttachment.middleCenter);
        this.addChild(z);
    }

    public static HolosphereEntryData createEntry(ItemStack stack) {
        var entry = new HolosphereEntryData() {
            @Override
            public ItemStack getDefaultStack() {
                return stack;
            }
        };
        entry.key = KEY;
        entry.item = stack.getItem();
        entry.icon = new GlyphData(GuiTextures.toolActions, 256 - 14, 0);
        return entry;
    }
}
