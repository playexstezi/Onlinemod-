package ru.playexstezi.umbra.network.packet;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import ru.playexstezi.umbra.capability.ShadowCapabilityEvents;
public final class ToggleLivingArmorC2S {
 public static void encode(ToggleLivingArmorC2S m,FriendlyByteBuf b){}
 public static ToggleLivingArmorC2S decode(FriendlyByteBuf b){return new ToggleLivingArmorC2S();}
 public static void handle(ToggleLivingArmorC2S m,Supplier<NetworkEvent.Context> s){
  NetworkEvent.Context c=s.get();c.enqueueWork(()->{ServerPlayer p=c.getSender();if(p!=null)ShadowCapabilityEvents.ForgeEvents.toggleLivingArmor(p);});c.setPacketHandled(true);
 }
}