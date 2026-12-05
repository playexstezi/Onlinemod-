package ru.playexstezi.umbra.capability;
import net.minecraft.nbt.CompoundTag;
import ru.playexstezi.umbra.heritage.Heritage;
public interface ShadowData {
 Heritage getHeritage();void setHeritage(Heritage v);boolean hasChosenHeritage();void setHeritageChosen(boolean v);
 int getAwakeningStage();void setAwakeningStage(int v);int getAwakeningTimer();void setAwakeningTimer(int v);int getAwakeningDelay();void setAwakeningDelay(int v);int getCorruptionTimer();void setCorruptionTimer(int v);
 float getEnergy();void setEnergy(float v);float getTrust();void setTrust(float v);boolean hasAwakened();void setAwakened(boolean v);boolean isShadowFormActive();void setShadowFormActive(boolean v);
 boolean isLivingArmorActive();void setLivingArmorActive(boolean v);int getLivingArmorStage();void setLivingArmorStage(int v);int getLivingArmorTimer();void setLivingArmorTimer(int v);int getLivingArmorHits();void setLivingArmorHits(int v);int getLivingArmorCooldown();void setLivingArmorCooldown(int v);
 void copyFrom(ShadowData o);CompoundTag save();void load(CompoundTag t);
}