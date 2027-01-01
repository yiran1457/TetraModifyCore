package net.tetra.modify.core.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.damagesource.DamageContainer;
import net.tetra.modify.api.event.LivingDamageEvent;
import net.tetra.modify.api.event.LivingHurtEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings("Duplicates")
@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity {
    protected PlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Inject(method = "actuallyHurt", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/common/damagesource/DamageContainer;getNewDamage()F", ordinal = 0), cancellable = true)
    private void hurtWrapper(DamageSource src, float amount, CallbackInfo ci) {
        DamageContainer container = damageContainers.peek();
        LivingHurtEvent preEvent = new LivingHurtEvent.Pre(this, src, container.getNewDamage());
        amount = NeoForge.EVENT_BUS.post(preEvent).isCanceled() ? 0.0F : preEvent.getResultAmount();
        if (amount != 0.0F) {
            LivingHurtEvent postEvent = new LivingHurtEvent.Post(this, src, amount);
            amount = NeoForge.EVENT_BUS.post(postEvent).isCanceled() ? 0.0F : postEvent.getResultAmount();
        }
        container.setNewDamage(amount);
        if (amount == 0.0F) {
            ci.cancel();
        }
    }

    @WrapOperation(method = "actuallyHurt", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/common/damagesource/DamageContainer;getNewDamage()F", ordinal = 3))
    private float damageWrapper(DamageContainer container, Operation<Float> original) {
        DamageSource src = container.getSource();
        LivingDamageEvent preEvent = new LivingDamageEvent.Pre(this, src, original.call(container));
        float amount = NeoForge.EVENT_BUS.post(preEvent).isCanceled() ? 0.0F : preEvent.getResultAmount();
        if (amount != 0.0F) {
            LivingDamageEvent postEvent = new LivingDamageEvent.Post(this, src, amount);
            amount = NeoForge.EVENT_BUS.post(postEvent).isCanceled() ? 0.0F : postEvent.getResultAmount();
        }
        container.setNewDamage(amount);
        return amount;
    }
}
