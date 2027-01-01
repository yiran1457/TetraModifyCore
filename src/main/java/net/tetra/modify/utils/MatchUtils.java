package net.tetra.modify.utils;

import net.minecraft.world.item.ItemStack;
import se.mickelus.tetra.TetraRegistries;
import se.mickelus.tetra.items.modular.IModularItem;

public class MatchUtils {
    public static boolean matchItem(ItemStack stack, ItemStack other) {
        if (!(stack.getItem() instanceof IModularItem item)) return false;
        if (!(other.getItem() instanceof IModularItem)) return false;
        if (stack == other) return true;
        if (stack.getItem() != other.getItem()) return false;
        if (stack.has(TetraRegistries.modularData.get()) && other.has(TetraRegistries.modularData.get())) {
            return item.getIdentifier(stack).equals(item.getIdentifier(other));
        }
        return true;
    }
}
