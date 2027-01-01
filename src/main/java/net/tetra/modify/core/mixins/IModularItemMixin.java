package net.tetra.modify.core.mixins;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.tetra.modify.wrapper.IModularItemWrapper;
import org.spongepowered.asm.mixin.Mixin;
import se.mickelus.tetra.items.modular.IModularItem;

@Mixin(IModularItem.class)
public interface IModularItemMixin extends IModularItem {
    @Override
    default void tickHoningProgression(LivingEntity entity, ItemStack itemStack, int multiplier) {
        IModularItemWrapper.tickHoningProgression(entity, itemStack, multiplier);
    }
}
