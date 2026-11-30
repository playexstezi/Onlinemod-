package ru.playexstezi.umbra.network.packet;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import ru.playexstezi.umbra.client.ClientPacketHandler;
import java.util.function.Supplier;
public class OpenHeritageScreenS2C {
 public static void encode(OpenHeritageScreenS2C msg,FriendlyByteBuf buf){}
 public static OpenHeritageScreenS2C decode(FriendlyByteBuf buf){return new OpenHeritageScreenS2C();}
 public static void handle(OpenHeritageScreenS2C msg,Supplier<NetworkEvent.Context> ctx){
  ctx.get().enqueueWork(()->DistExecutor.unsafeRunWhenOn(Dist.CLIENT,()->ClientPacketHandler::openHeritageScreen));
  ctx.get().setPacketHandled(true);
 }
}
