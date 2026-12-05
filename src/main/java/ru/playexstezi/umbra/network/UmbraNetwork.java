package ru.playexstezi.umbra.network;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.network.packet.ChooseHeritageC2S;
import ru.playexstezi.umbra.network.packet.OpenHeritageScreenS2C;
import ru.playexstezi.umbra.network.packet.SyncShadowDataS2C;
import ru.playexstezi.umbra.network.packet.ToggleShadowFormC2S;
import ru.playexstezi.umbra.network.packet.ToggleLivingArmorC2S;
public final class UmbraNetwork {
 private static final String PROTOCOL="1";
 public static final SimpleChannel CHANNEL=NetworkRegistry.newSimpleChannel(new ResourceLocation(Umbra.MOD_ID,"main"),()->PROTOCOL,PROTOCOL::equals,PROTOCOL::equals);
 private static boolean registered=false;
 private UmbraNetwork(){}
 public static synchronized void register(){
  if(registered)return;
  CHANNEL.registerMessage(0,OpenHeritageScreenS2C.class,OpenHeritageScreenS2C::encode,OpenHeritageScreenS2C::decode,OpenHeritageScreenS2C::handle);
  CHANNEL.registerMessage(1,ChooseHeritageC2S.class,ChooseHeritageC2S::encode,ChooseHeritageC2S::decode,ChooseHeritageC2S::handle);
  CHANNEL.registerMessage(2,SyncShadowDataS2C.class,SyncShadowDataS2C::encode,SyncShadowDataS2C::decode,SyncShadowDataS2C::handle);
  CHANNEL.registerMessage(3,ToggleShadowFormC2S.class,ToggleShadowFormC2S::encode,ToggleShadowFormC2S::decode,ToggleShadowFormC2S::handle);
  CHANNEL.registerMessage(4,ToggleLivingArmorC2S.class,ToggleLivingArmorC2S::encode,ToggleLivingArmorC2S::decode,ToggleLivingArmorC2S::handle);
  registered=true;
 }
}
