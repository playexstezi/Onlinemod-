package ru.playexstezi.umbra.client.screen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.playexstezi.umbra.heritage.Heritage;
import ru.playexstezi.umbra.network.UmbraNetwork;
import ru.playexstezi.umbra.network.packet.ChooseHeritageC2S;
public class HeritageSelectionScreen extends Screen {
 private static final Heritage[] CHOICES={Heritage.ABSORPTION,Heritage.MOVEMENT,Heritage.CREATION,Heritage.DISTORTION};
 public HeritageSelectionScreen(){super(Component.translatable("screen.umbra.heritage.title"));}
 @Override protected void init(){
  int w=Math.min(240,width-40);int x=(width-w)/2;int top=Math.max(82,height/2-75);
  for(int i=0;i<CHOICES.length;i++){Heritage h=CHOICES[i];int y=top+i*27;
   addRenderableWidget(Button.builder(Component.translatable("heritage.umbra."+h.serializedName()),b->choose(h)).bounds(x,y,w,22).build());
  }
  addRenderableWidget(Button.builder(Component.translatable("screen.umbra.heritage.decline"),b->choose(Heritage.NONE)).bounds(x,top+CHOICES.length*27+8,w,22).build());
 }
 private void choose(Heritage h){UmbraNetwork.CHANNEL.sendToServer(new ChooseHeritageC2S(h));onClose();}
 @Override public void render(GuiGraphics g,int mx,int my,float partial){
  renderBackground(g);g.drawCenteredString(font,title,width/2,34,0xFFFFFF);
  g.drawCenteredString(font,Component.translatable("screen.umbra.heritage.subtitle"),width/2,54,0xB8B8B8);
  super.render(g,mx,my,partial);
 }
 @Override public boolean shouldCloseOnEsc(){return false;}
}
