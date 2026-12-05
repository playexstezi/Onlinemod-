package ru.playexstezi.umbra.capability;
import net.minecraft.nbt.CompoundTag;
import ru.playexstezi.umbra.heritage.Heritage;
public interface ShadowData {
 Heritage getHeritage(); void setHeritage(Heritage value);
 boolean hasChosenHeritage(); void setHeritageChosen(boolean chosen);
 int getAwakeningStage(); void setAwakeningStage(int value);
 int getAwakeningTimer(); void setAwakeningTimer(int value);
 int getAwakeningDelay(); void setAwakeningDelay(int value);
 int getCorruptionTimer(); void setCorruptionTimer(int value);
 float getEnergy(); void setEnergy(float value);
 float getTrust(); void setTrust(float value);
 boolean hasAwakened(); void setAwakened(boolean value);
 boolean isShadowFormActive(); void setShadowFormActive(boolean value);
 void copyFrom(ShadowData other); CompoundTag save(); void load(CompoundTag tag);
}
