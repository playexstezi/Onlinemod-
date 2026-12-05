package ru.playexstezi.umbra.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import ru.playexstezi.umbra.capability.ShadowCapabilityEvents;
import ru.playexstezi.umbra.capability.ShadowDataProvider;
import java.util.function.Supplier;

public final class ToggleShadowFormC2S {
    public static void encode(ToggleShadowFormC2S message, FriendlyByteBuf buffer) {}
    public static ToggleShadowFormC2S decode(FriendlyByteBuf buffer) { return new ToggleShadowFormC2S(); }

    public static void handle(ToggleShadowFormC2S message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null) return;
            player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data -> {
                if (!data.hasAwakened() || data.getAwakeningStage() < 4) return;
                data.setShadowFormActive(!data.isShadowFormActive());
                ShadowCapabilityEvents.ForgeEvents.sync(player, data);
            });
        });
        context.setPacketHandled(true);
    }
}
