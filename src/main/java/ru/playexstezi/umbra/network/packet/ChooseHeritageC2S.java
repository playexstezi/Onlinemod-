package ru.playexstezi.umbra.network.packet;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import ru.playexstezi.umbra.capability.ShadowDataProvider;
import ru.playexstezi.umbra.capability.ShadowCapabilityEvents;
import ru.playexstezi.umbra.heritage.Heritage;
import java.util.function.Supplier;
public class ChooseHeritageC2S {
 private final Heritage heritage;
 public ChooseHeritageC2S(Heritage h){heritage=h==null?Heritage.NONE:h;}
 public static void encode(ChooseHeritageC2S m,FriendlyByteBuf b){b.writeUtf(m.heritage.serializedName());}
 public static ChooseHeritageC2S decode(FriendlyByteBuf b){return new ChooseHeritageC2S(Heritage.fromId(b.readUtf(32)));}
 public static void handle(ChooseHeritageC2S m,Supplier<NetworkEvent.Context> c){
  NetworkEvent.Context n=c.get(); n.enqueueWork(()->{
   ServerPlayer p=n.getSender(); if(p==null)return;
   p.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(d->{
    if(d.hasChosenHeritage())return;
    Heritage selected=m.heritage==Heritage.NULL?Heritage.NONE:m.heritage;
    d.setHeritage(selected); d.setHeritageChosen(true);
    if(selected!=Heritage.NONE){d.setAwakeningTimer(0);d.setAwakeningDelay(2400+p.getRandom().nextInt(7200));}
    else d.setAwakeningDelay(0);
    ShadowCapabilityEvents.ForgeEvents.sync(p,d);
   });
  }); n.setPacketHandled(true);
 }
}