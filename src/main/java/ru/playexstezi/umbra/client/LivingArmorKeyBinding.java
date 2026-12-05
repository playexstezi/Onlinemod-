package ru.playexstezi.umbra.client;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.network.UmbraNetwork;
import ru.playexstezi.umbra.network.packet.ToggleLivingArmorC2S;
public final class LivingArmorKeyBinding {
 private static final KeyMapping TOGGLE=new KeyMapping("key.umbra.toggle_living_armor",InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_H,"key.categories.umbra");
 private LivingArmorKeyBinding(){}
 @Mod.EventBusSubscriber(modid=Umbra.MOD_ID,bus=Mod.EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
 public static final class ModEvents{@SubscribeEvent public static void register(RegisterKeyMappingsEvent e){e.register(TOGGLE);}}
 @Mod.EventBusSubscriber(modid=Umbra.MOD_ID,value=Dist.CLIENT)
 public static final class ForgeEvents{@SubscribeEvent public static void tick(TickEvent.ClientTickEvent e){
  if(e.phase!=TickEvent.Phase.END)return;Minecraft m=Minecraft.getInstance();if(m.player==null||m.level==null)return;
  while(TOGGLE.consumeClick())UmbraNetwork.CHANNEL.sendToServer(new ToggleLivingArmorC2S());
 }}
}