package ru.playexstezi.umbra.client;
import net.minecraft.client.Minecraft;
import ru.playexstezi.umbra.client.screen.HeritageSelectionScreen;
import ru.playexstezi.umbra.capability.ShadowDataProvider;
import ru.playexstezi.umbra.heritage.Heritage;
public final class ClientPacketHandler {
 private ClientPacketHandler(){}
 public static void openHeritageScreen(){Minecraft mc=Minecraft.getInstance();if(mc.player!=null)mc.setScreen(new HeritageSelectionScreen());}
 public static void applyShadowData(int entityId,String heritage,boolean chosen,boolean awakened,int stage,float energy,float trust,boolean shadowFormActive){
  Minecraft mc=Minecraft.getInstance();
  if(mc.level==null)return;
  net.minecraft.world.entity.Entity entity=mc.level.getEntity(entityId);
  if(entity instanceof net.minecraft.world.entity.player.Player player){
   player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data->{
    data.setHeritage(Heritage.fromId(heritage));data.setHeritageChosen(chosen);
    data.setAwakened(awakened);data.setAwakeningStage(stage);data.setEnergy(energy);data.setTrust(trust);data.setShadowFormActive(shadowFormActive);
   });
  }
 }
}
