package com.kunada.instamine;

//? if fabric {
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.world.InteractionResult;

/** Fabric entry point. */
public class KunadasDeepslateInstamine implements ModInitializer {
    @Override
    public void onInitialize() {
        AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> {
            if (level.isClientSide()) return InteractionResult.PASS;

            if (InstamineLogic.canInstamine(player, level, pos)) {
                level.destroyBlock(pos, true, player);
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });
    }
}
//?}
