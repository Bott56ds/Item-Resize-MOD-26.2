package com.bottmc.itemsize.mixin;

import com.bottmc.itemsize.SizeFlag;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Marks golden apples and totems held in a hand.
@Mixin(ItemModelResolver.class)
public class ItemModelResolverMixin {
    @Inject(method = "appendItemLayers", at = @At("HEAD"))
    private void itemsize$mark(CallbackInfo ci,
                               @Local(argsOnly = true) ItemStackRenderState state,
                               @Local(argsOnly = true) ItemStack stack,
                               @Local(argsOnly = true) ItemDisplayContext context) {
        boolean inHand = context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                || context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
                || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND
                || context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
        int type = 0;
        if (inHand && (stack.getItem() == Items.GOLDEN_APPLE || stack.getItem() == Items.ENCHANTED_GOLDEN_APPLE)) type = 1;
        else if (inHand && stack.getItem() == Items.TOTEM_OF_UNDYING) type = 2;
        ((SizeFlag) state).itemsize$setType(type);
    }
}
