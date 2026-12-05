package ru.playexstezi.umbra.client.render;

import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.playexstezi.umbra.Umbra;

@Mod.EventBusSubscriber(modid = Umbra.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class UmbraClientEvents {
    private UmbraClientEvents() {}

    @SubscribeEvent
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerRenderer renderer : event.getSkins().values()) {
            renderer.addLayer(new ShadowVisualLayer(renderer));
        }
    }
}
