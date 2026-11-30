package ru.playexstezi.umbra.client;
import net.minecraft.client.Minecraft;
import ru.playexstezi.umbra.client.screen.HeritageSelectionScreen;
public final class ClientPacketHandler {
 private ClientPacketHandler(){}
 public static void openHeritageScreen(){Minecraft mc=Minecraft.getInstance();if(mc.player!=null)mc.setScreen(new HeritageSelectionScreen());}
}
