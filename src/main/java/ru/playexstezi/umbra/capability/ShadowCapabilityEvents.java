package ru.playexstezi.umbra.capability;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.network.UmbraNetwork;
import ru.playexstezi.umbra.network.packet.OpenHeritageScreenS2C;
@Mod.EventBusSubscriber(modid=Umbra.MOD_ID,bus=Mod.EventBusSubscriber.Bus.MOD)
public final class ShadowCapabilityEvents {
 private ShadowCapabilityEvents(){}
 @SubscribeEvent public static void registerCapabilities(RegisterCapabilitiesEvent e){e.register(ShadowData.class);}
 @Mod.EventBusSubscriber(modid=Umbra.MOD_ID)
 public static final class ForgeEvents {
  private static final ResourceLocation KEY=new ResourceLocation(Umbra.MOD_ID,"shadow_data");
  private ForgeEvents(){}
  @SubscribeEvent public static void attachCapabilities(AttachCapabilitiesEvent<Entity> e){
   if(e.getObject() instanceof Player){ShadowDataProvider p=new ShadowDataProvider();e.addCapability(KEY,p);e.addListener(p::invalidate);}
  }
  @SubscribeEvent public static void clonePlayer(PlayerEvent.Clone e){
   e.getOriginal().reviveCaps();
   e.getOriginal().getCapability(ShadowDataProvider.CAPABILITY).ifPresent(old->e.getEntity().getCapability(ShadowDataProvider.CAPABILITY).ifPresent(now->now.copyFrom(old)));
   e.getOriginal().invalidateCaps();
  }
  @SubscribeEvent public static void playerLoggedIn(PlayerEvent.PlayerLoggedInEvent e){
   if(e.getEntity() instanceof net.minecraft.server.level.ServerPlayer player){
    player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data->{
     if(!data.hasChosenHeritage())UmbraNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(()->player),new OpenHeritageScreenS2C());
    });
   }
  }
 }
}
