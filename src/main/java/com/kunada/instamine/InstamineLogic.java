package com.kunada.instamine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

/**
 * The rule shared by the Fabric and NeoForge versions:
 * deepslate breaks instantly with an Efficiency V pickaxe while the player has Haste II or higher.
 *
 * Lines between `//? if ...` comments are switched on or off by Stonecutter per Minecraft version.
 */
public final class InstamineLogic {
    private InstamineLogic() {}

    public static boolean canInstamine(Player player, Level level, BlockPos pos) {
        if (!level.getBlockState(pos).is(Blocks.DEEPSLATE)) return false;

        ItemStack stack = player.getMainHandItem();
        if (!stack.is(ItemTags.PICKAXES)) return false;

        //? if >=1.21.2 {
        Holder<Enchantment> efficiency = level.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY);
        //?} else {
        /*Holder<Enchantment> efficiency = level.registryAccess()
                .registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.EFFICIENCY);
        *///?}
        if (EnchantmentHelper.getItemEnchantmentLevel(efficiency, stack) < 5) return false;

        // Mojang renamed DIG_SPEED to HASTE
        //? if >=1.21.5 {
        Holder<MobEffect> hasteEffect = MobEffects.HASTE;
        //?} else {
        /*Holder<MobEffect> hasteEffect = MobEffects.DIG_SPEED;
        *///?}
        MobEffectInstance haste = player.getEffect(hasteEffect);
        // Amplifier 0 = Haste I, 1 = Haste II
        return haste != null && haste.getAmplifier() >= 1;
    }
}
