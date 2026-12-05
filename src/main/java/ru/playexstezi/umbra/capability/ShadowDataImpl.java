package ru.playexstezi.umbra.capability;
import net.minecraft.nbt.CompoundTag;
import ru.playexstezi.umbra.heritage.Heritage;
public final class ShadowDataImpl implements ShadowData {
 private Heritage heritage=Heritage.NONE;private boolean heritageChosen;private int stage,awakeningTimer,awakeningDelay,corruptionTimer;private float energy,trust;private boolean awakened,shadowFormActive,livingArmorActive;private int livingArmorStage,livingArmorTimer,livingArmorHits,livingArmorCooldown;
 public Heritage getHeritage(){return heritage;}public void setHeritage(Heritage v){heritage=v==null?Heritage.NONE:v;}
 public boolean hasChosenHeritage(){return heritageChosen;}public void setHeritageChosen(boolean v){heritageChosen=v;}
 public int getAwakeningStage(){return stage;}public void setAwakeningStage(int v){stage=Math.max(0,Math.min(4,v));if(stage<4)shadowFormActive=false;}
 public int getAwakeningTimer(){return awakeningTimer;}public void setAwakeningTimer(int v){awakeningTimer=Math.max(0,v);}
 public int getAwakeningDelay(){return awakeningDelay;}public void setAwakeningDelay(int v){awakeningDelay=Math.max(0,v);}
 public int getCorruptionTimer(){return corruptionTimer;}public void setCorruptionTimer(int v){corruptionTimer=Math.max(0,v);}
 public float getEnergy(){return energy;}public void setEnergy(float v){energy=Math.max(0F,Math.min(100F,v));}
 public float getTrust(){return trust;}public void setTrust(float v){trust=Math.max(-100F,Math.min(100F,v));}
 public boolean hasAwakened(){return awakened;}public void setAwakened(boolean v){awakened=v;if(!v)shadowFormActive=false;}
 public boolean isShadowFormActive(){return shadowFormActive;}public void setShadowFormActive(boolean v){shadowFormActive=v&&awakened&&stage>=4;}
 public boolean isLivingArmorActive(){return livingArmorActive;}public void setLivingArmorActive(boolean v){livingArmorActive=v;}
 public int getLivingArmorStage(){return livingArmorStage;}public void setLivingArmorStage(int v){livingArmorStage=Math.max(0,Math.min(5,v));}
 public int getLivingArmorTimer(){return livingArmorTimer;}public void setLivingArmorTimer(int v){livingArmorTimer=Math.max(0,v);}
 public int getLivingArmorHits(){return livingArmorHits;}public void setLivingArmorHits(int v){livingArmorHits=Math.max(0,Math.min(7,v));}
 public int getLivingArmorCooldown(){return livingArmorCooldown;}public void setLivingArmorCooldown(int v){livingArmorCooldown=Math.max(0,v);}
 public void copyFrom(ShadowData o){setHeritage(o.getHeritage());setHeritageChosen(o.hasChosenHeritage());setAwakeningStage(o.getAwakeningStage());setAwakeningTimer(o.getAwakeningTimer());setAwakeningDelay(o.getAwakeningDelay());setCorruptionTimer(o.getCorruptionTimer());setEnergy(o.getEnergy());setTrust(o.getTrust());setAwakened(o.hasAwakened());setShadowFormActive(o.isShadowFormActive());setLivingArmorActive(o.isLivingArmorActive());setLivingArmorStage(o.getLivingArmorStage());setLivingArmorTimer(o.getLivingArmorTimer());setLivingArmorHits(o.getLivingArmorHits());setLivingArmorCooldown(o.getLivingArmorCooldown());}
 public CompoundTag save(){CompoundTag t=new CompoundTag();t.putString("Heritage",heritage.serializedName());t.putBoolean("HeritageChosen",heritageChosen);t.putInt("AwakeningStage",stage);t.putInt("AwakeningTimer",awakeningTimer);t.putInt("AwakeningDelay",awakeningDelay);t.putInt("CorruptionTimer",corruptionTimer);t.putFloat("Energy",energy);t.putFloat("Trust",trust);t.putBoolean("Awakened",awakened);t.putBoolean("ShadowFormActive",shadowFormActive);t.putBoolean("LivingArmorActive",livingArmorActive);t.putInt("LivingArmorStage",livingArmorStage);t.putInt("LivingArmorTimer",livingArmorTimer);t.putInt("LivingArmorHits",livingArmorHits);t.putInt("LivingArmorCooldown",livingArmorCooldown);return t;}
 public void load(CompoundTag t){setHeritage(Heritage.fromId(t.getString("Heritage")));setHeritageChosen(t.getBoolean("HeritageChosen"));setAwakeningStage(t.getInt("AwakeningStage"));setAwakeningTimer(t.getInt("AwakeningTimer"));setAwakeningDelay(t.getInt("AwakeningDelay"));setCorruptionTimer(t.getInt("CorruptionTimer"));setEnergy(t.getFloat("Energy"));setTrust(t.getFloat("Trust"));setAwakened(t.getBoolean("Awakened"));setShadowFormActive(t.getBoolean("ShadowFormActive"));setLivingArmorActive(t.getBoolean("LivingArmorActive"));setLivingArmorStage(t.getInt("LivingArmorStage"));setLivingArmorTimer(t.getInt("LivingArmorTimer"));setLivingArmorHits(t.getInt("LivingArmorHits"));setLivingArmorCooldown(t.getInt("LivingArmorCooldown"));}
}