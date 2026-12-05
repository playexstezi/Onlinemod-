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
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ShadowFormModel.LAYER, ShadowFormModel::createLayer);
        event.registerLayerDefinition(LivingArmorVisualLayer.LAYER, LivingArmorVisualLayer::createLayer);
    }

    @SubscribeEvent
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (String skinName : event.getSkins()) {
            PlayerRenderer renderer = event.getSkin(skinName);
            if (renderer != null) {
                renderer.addLayer(new ShadowVisualLayer(renderer));
                renderer.addLayer(new LivingArmorVisualLayer(renderer));
            }
        }
    }
}
