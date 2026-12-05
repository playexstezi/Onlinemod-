package ru.playexstezi.umbra.capability;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.heritage.Heritage;
import ru.playexstezi.umbra.network.UmbraNetwork;
import ru.playexstezi.umbra.network.packet.OpenHeritageScreenS2C;
import ru.playexstezi.umbra.network.packet.SyncShadowDataS2C;
@Mod.EventBusSubscriber(modid=Umbra.MOD_ID,bus=Mod.EventBusSubscriber.Bus.MOD)
public final class ShadowCapabilityEvents {
 private ShadowCapabilityEvents(){}
 @SubscribeEvent public static void registerCapabilities(RegisterCapabilitiesEvent e){e.register(ShadowData.class);}
 @Mod.EventBusSubscriber(modid=Umbra.MOD_ID)
 public static final class ForgeEvents {
  private static final ResourceLocation KEY=new ResourceLocation(Umbra.MOD_ID,"shadow_data");
  private static final int TICKS_PER_CORRUPTION_STAGE=6000;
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
   if(e.getEntity() instanceof ServerPlayer player) player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data->{
    if(!data.hasChosenHeritage())UmbraNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(()->player),new OpenHeritageScreenS2C());
    sync(player,data);
   });
  }
  @SubscribeEvent public static void startTracking(PlayerEvent.StartTracking e){
   if(e.getEntity() instanceof ServerPlayer watcher && e.getTarget() instanceof ServerPlayer target){
    target.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data->
     UmbraNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(()->watcher),new SyncShadowDataS2C(target.getId(),data)));
   }
  }
  @SubscribeEvent public static void playerTick(TickEvent.PlayerTickEvent e){
   if(e.phase!=TickEvent.Phase.END || !(e.player instanceof ServerPlayer player))return;
   player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data->{
    if(!data.hasChosenHeritage() || data.getHeritage()==Heritage.NONE)return;
    if(!data.hasAwakened()){
     int timer=data.getAwakeningTimer()+1; data.setAwakeningTimer(timer);
     if(data.getAwakeningDelay()>0 && timer>=data.getAwakeningDelay())awaken(player,data);
     return;
    }
    if(data.getAwakeningStage()<4){
     int corruptionTimer=data.getCorruptionTimer()+1;
     data.setCorruptionTimer(corruptionTimer);
     if(corruptionTimer>=TICKS_PER_CORRUPTION_STAGE){
      data.setCorruptionTimer(0);
      data.setAwakeningStage(data.getAwakeningStage()+1);
      ServerLevel level=player.serverLevel();
      level.sendParticles(ParticleTypes.SOUL,player.getX(),player.getY()+0.9D,player.getZ(),12,0.35D,0.55D,0.35D,0.01D);
      level.playSound(null,player.blockPosition(),SoundEvents.AMETHYST_BLOCK_CHIME,SoundSource.PLAYERS,0.55F,0.75F);
      player.sendSystemMessage(Component.translatable("message.umbra.corruption.stage",data.getAwakeningStage()));
      sync(player,data);
     }
    }
   });
  }
  public static void sync(ServerPlayer player,ShadowData data){
   UmbraNetwork.CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(()->player),new SyncShadowDataS2C(player.getId(),data));
  }
  private static void awaken(ServerPlayer player,ShadowData data){
   data.setAwakened(true); data.setAwakeningStage(1); data.setCorruptionTimer(0); data.setEnergy(20F);
   ServerLevel level=player.serverLevel();
   level.sendParticles(ParticleTypes.SOUL,player.getX(),player.getY()+1.0D,player.getZ(),36,0.55D,0.8D,0.55D,0.025D);
   level.sendParticles(ParticleTypes.LARGE_SMOKE,player.getX(),player.getY()+1.0D,player.getZ(),22,0.45D,0.65D,0.45D,0.015D);
   level.playSound(null,player.blockPosition(),SoundEvents.ENDERMAN_STARE,SoundSource.PLAYERS,0.85F,0.65F);
   player.addEffect(new MobEffectInstance(MobEffects.DARKNESS,50,0,false,false,true));
   player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,50,1,false,false,false));
   player.sendSystemMessage(Component.translatable("message.umbra.awakening.title"));
   player.sendSystemMessage(Component.translatable("message.umbra.awakening.voice."+data.getHeritage().serializedName()));
   player.sendSystemMessage(Component.translatable("message.umbra.awakening.after"));
   sync(player,data);
   Umbra.LOGGER.info("Player {} experienced their first UMBRA awakening ({})",player.getGameProfile().getName(),data.getHeritage().serializedName());
  }
 }
}
