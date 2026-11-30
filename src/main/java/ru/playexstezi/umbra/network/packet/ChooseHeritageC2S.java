package ru.playexstezi.umbra.network.packet;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import ru.playexstezi.umbra.capability.ShadowDataProvider;
import ru.playexstezi.umbra.heritage.Heritage;
import java.util.function.Supplier;
public class ChooseHeritageC2S {
 private final Heritage heritage;
 public ChooseHeritageC2S(Heritage h){heritage=h==null?Heritage.NONE:h;}
 public static void encode(ChooseHeritageC2S msg,FriendlyByteBuf buf){buf.writeUtf(msg.heritage.serializedName());}
 public static ChooseHeritageC2S decode(FriendlyByteBuf buf){return new ChooseHeritageC2S(Heritage.fromId(buf.readUtf(32)));}
 public static void handle(ChooseHeritageC2S msg,Supplier<NetworkEvent.Context> ctx){
  NetworkEvent.Context network=ctx.get();
  network.enqueueWork(()->{
   ServerPlayer player=network.getSender(); if(player==null)return;
   player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data->{
    if(data.hasChosenHeritage())return;
    Heritage selected=msg.heritage==Heritage.NULL?Heritage.NONE:msg.heritage;
    data.setHeritage(selected); data.setHeritageChosen(true);
   });
  });
  network.setPacketHandled(true);
 }
}
