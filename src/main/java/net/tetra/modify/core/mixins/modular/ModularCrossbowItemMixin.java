package net.tetra.modify.core.mixins.modular;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.tetra.modify.api.event.ModularGetterProjectileEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import se.mickelus.tetra.items.modular.impl.crossbow.ModularCrossbowItemImpl;

@Mixin(ModularCrossbowItemImpl.class)
public class ModularCrossbowItemMixin {
    @Shadow(remap = false)
    protected ItemStack shootableDummy;

    @WrapOperation(method = "reload", at = @At(value = "INVOKE", target = "Lse/mickelus/tetra/items/modular/impl/crossbow/ModularCrossbowItemImpl;findAmmo(Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;"),remap = false)
    private ItemStack tmc$reload$findAmmo(ModularCrossbowItemImpl instance, LivingEntity entity, Operation<ItemStack> original, @Local(argsOnly = true) ItemStack crossbowStack) {
        if (entity instanceof Player player) {
            return ModularGetterProjectileEvent.onGetter(instance, player, shootableDummy, crossbowStack);
        }
        return original.call(instance, entity);
    }

    @WrapOperation(method = "use", at = @At(value = "INVOKE", target = "Lse/mickelus/tetra/items/modular/impl/crossbow/ModularCrossbowItemImpl;findAmmo(Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;",remap = false))
    private ItemStack tmc$use$findAmmo(ModularCrossbowItemImpl instance, LivingEntity entity, Operation<ItemStack> original, @Local(name = "itemstack") ItemStack itemstack) {
        return ModularGetterProjectileEvent.onGetter(instance, (Player) entity, shootableDummy, itemstack);
    }
}
