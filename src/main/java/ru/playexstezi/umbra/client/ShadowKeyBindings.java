package ru.playexstezi.umbra.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.network.UmbraNetwork;
import ru.playexstezi.umbra.network.packet.ToggleShadowFormC2S;

public final class ShadowKeyBindings {
    private static final KeyMapping TOGGLE_SHADOW = new KeyMapping(
            "key.umbra.toggle_shadow",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "key.categories.umbra"
    );

    private ShadowKeyBindings() {}

    @Mod.EventBusSubscriber(modid = Umbra.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class ModEvents {
        private ModEvents() {}
        @SubscribeEvent
        public static void registerKeys(RegisterKeyMappingsEvent event) {
            event.register(TOGGLE_SHADOW);
        }
    }

    @Mod.EventBusSubscriber(modid = Umbra.MOD_ID, value = Dist.CLIENT)
    public static final class ForgeEvents {
        private ForgeEvents() {}
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player == null || minecraft.level == null) return;
            while (TOGGLE_SHADOW.consumeClick()) {
                UmbraNetwork.CHANNEL.sendToServer(new ToggleShadowFormC2S());
            }
        }
    }
}
