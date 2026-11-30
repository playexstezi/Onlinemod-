package ru.playexstezi.umbra.capability;
import net.minecraft.nbt.CompoundTag;
import ru.playexstezi.umbra.heritage.Heritage;
public interface ShadowData {
 Heritage getHeritage(); void setHeritage(Heritage value);
 int getAwakeningStage(); void setAwakeningStage(int value);
 float getEnergy(); void setEnergy(float value);
 float getTrust(); void setTrust(float value);
 boolean hasAwakened(); void setAwakened(boolean value);
 void copyFrom(ShadowData other); CompoundTag save(); void load(CompoundTag tag);
}
