package ru.playexstezi.umbra.capability;
import net.minecraft.resources.ResourceLocation; import net.minecraft.world.entity.Entity; import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent; import net.minecraftforge.event.AttachCapabilitiesEvent; import net.minecraftforge.event.entity.player.PlayerEvent; import net.minecraftforge.eventbus.api.SubscribeEvent; import net.minecraftforge.fml.common.Mod; import ru.playexstezi.umbra.Umbra;
@Mod.EventBusSubscriber(modid=Umbra.MOD_ID,bus=Mod.EventBusSubscriber.Bus.MOD)
public final class ShadowCapabilityEvents {
 @SubscribeEvent public static void register(RegisterCapabilitiesEvent e){e.register(ShadowData.class);}
 @Mod.EventBusSubscriber(modid=Umbra.MOD_ID) public static final class ForgeEvents {
  private static final ResourceLocation KEY=new ResourceLocation(Umbra.MOD_ID,"shadow_data");
  @SubscribeEvent public static void attach(AttachCapabilitiesEvent<Entity> e){if(e.getObject() instanceof Player){ShadowDataProvider p=new ShadowDataProvider();e.addCapability(KEY,p);e.addListener(p::invalidate);}}
  @SubscribeEvent public static void clonePlayer(PlayerEvent.Clone e){e.getOriginal().reviveCaps();e.getOriginal().getCapability(ShadowDataProvider.CAPABILITY).ifPresent(old->e.getEntity().getCapability(ShadowDataProvider.CAPABILITY).ifPresent(now->now.copyFrom(old)));e.getOriginal().invalidateCaps();}
 }
}
