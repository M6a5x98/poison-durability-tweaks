package m6a5x98.durability_tweaks.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
public class ItemStackMixin {

    @Inject(at = @At("HEAD"), method = "setDamageValue", cancellable = true)
    private void onDamage(int value, CallbackInfo ci) {
        ItemStack stack = (ItemStack) (Object) this;
        if (stack.isEnchanted()) {
            ci.cancel();
        }
    }

    @Inject(at = @At("HEAD"), method = "enchant")
    private void onEnchant(
        final Holder<Enchantment> enchantment,
        final int level,
        CallbackInfo ci
    ) {
        ItemStack stack = (ItemStack) (Object) this;
        stack.setDamageValue(0);
    }
}
