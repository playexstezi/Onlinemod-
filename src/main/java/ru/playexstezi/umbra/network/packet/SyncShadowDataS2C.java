package ru.playexstezi.umbra.network.packet;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import ru.playexstezi.umbra.capability.ShadowData;
import ru.playexstezi.umbra.client.ClientPacketHandler;
import java.util.function.Supplier;
public final class SyncShadowDataS2C {
 private final int entityId; private final String heritage; private final boolean chosen; private final boolean awakened; private final int stage; private final float energy; private final float trust; private final boolean shadowFormActive;
 public SyncShadowDataS2C(int entityId,ShadowData data){this.entityId=entityId;this.heritage=data.getHeritage().serializedName();this.chosen=data.hasChosenHeritage();this.awakened=data.hasAwakened();this.stage=data.getAwakeningStage();this.energy=data.getEnergy();this.trust=data.getTrust();this.shadowFormActive=data.isShadowFormActive();}
 private SyncShadowDataS2C(int entityId,String heritage,boolean chosen,boolean awakened,int stage,float energy,float trust,boolean shadowFormActive){this.entityId=entityId;this.heritage=heritage;this.chosen=chosen;this.awakened=awakened;this.stage=stage;this.energy=energy;this.trust=trust;this.shadowFormActive=shadowFormActive;}
 public static void encode(SyncShadowDataS2C m,FriendlyByteBuf b){b.writeVarInt(m.entityId);b.writeUtf(m.heritage,32);b.writeBoolean(m.chosen);b.writeBoolean(m.awakened);b.writeVarInt(m.stage);b.writeFloat(m.energy);b.writeFloat(m.trust);b.writeBoolean(m.shadowFormActive);}
 public static SyncShadowDataS2C decode(FriendlyByteBuf b){return new SyncShadowDataS2C(b.readVarInt(),b.readUtf(32),b.readBoolean(),b.readBoolean(),b.readVarInt(),b.readFloat(),b.readFloat(),b.readBoolean());}
 public static void handle(SyncShadowDataS2C m,Supplier<NetworkEvent.Context> c){NetworkEvent.Context ctx=c.get();ctx.enqueueWork(()->DistExecutor.unsafeRunWhenOn(Dist.CLIENT,()->()->ClientPacketHandler.applyShadowData(m.entityId,m.heritage,m.chosen,m.awakened,m.stage,m.energy,m.trust,m.shadowFormActive)));ctx.setPacketHandled(true);}
}
