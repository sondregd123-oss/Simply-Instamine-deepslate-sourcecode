package com.kunada.instamine;

//? if neoforge {
/*import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/^* NeoForge entry point. ^/
@Mod("kunadas_deepslate_instamine")
public class KunadasDeepslateInstamineNeoForge {
    public KunadasDeepslateInstamineNeoForge(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(PlayerInteractEvent.LeftClickBlock.class,
                KunadasDeepslateInstamineNeoForge::onLeftClickBlock);
    }

    private static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        Level level = event.getLevel();
        if (level.isClientSide()) return;
        if (event.getAction() != PlayerInteractEvent.LeftClickBlock.Action.START) return;

        if (InstamineLogic.canInstamine(event.getEntity(), level, event.getPos())) {
            level.destroyBlock(event.getPos(), true, event.getEntity());
            event.setCanceled(true);
        }
    }
}
*///?}
