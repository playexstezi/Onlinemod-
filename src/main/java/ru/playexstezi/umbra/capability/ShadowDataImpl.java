package ru.playexstezi.umbra.capability;
import net.minecraft.nbt.CompoundTag;
import ru.playexstezi.umbra.heritage.Heritage;
public final class ShadowDataImpl implements ShadowData {
 private Heritage heritage=Heritage.NONE; private boolean heritageChosen; private int stage; private int awakeningTimer; private int awakeningDelay; private int corruptionTimer; private float energy; private float trust; private boolean awakened; private boolean shadowFormActive;
 public Heritage getHeritage(){return heritage;} public void setHeritage(Heritage v){heritage=v==null?Heritage.NONE:v;}
 public boolean hasChosenHeritage(){return heritageChosen;} public void setHeritageChosen(boolean v){heritageChosen=v;}
 public int getAwakeningStage(){return stage;} public void setAwakeningStage(int v){stage=Math.max(0,Math.min(4,v));if(stage<4)shadowFormActive=false;}
 public int getAwakeningTimer(){return awakeningTimer;} public void setAwakeningTimer(int v){awakeningTimer=Math.max(0,v);}
 public int getAwakeningDelay(){return awakeningDelay;} public void setAwakeningDelay(int v){awakeningDelay=Math.max(0,v);}
 public int getCorruptionTimer(){return corruptionTimer;} public void setCorruptionTimer(int v){corruptionTimer=Math.max(0,v);}
 public float getEnergy(){return energy;} public void setEnergy(float v){energy=Math.max(0F,Math.min(100F,v));}
 public float getTrust(){return trust;} public void setTrust(float v){trust=Math.max(-100F,Math.min(100F,v));}
 public boolean hasAwakened(){return awakened;} public void setAwakened(boolean v){awakened=v;if(!v)shadowFormActive=false;}
 public boolean isShadowFormActive(){return shadowFormActive;} public void setShadowFormActive(boolean v){shadowFormActive=v&&awakened&&stage>=4;}
 public void copyFrom(ShadowData o){setHeritage(o.getHeritage());setHeritageChosen(o.hasChosenHeritage());setAwakeningStage(o.getAwakeningStage());setAwakeningTimer(o.getAwakeningTimer());setAwakeningDelay(o.getAwakeningDelay());setCorruptionTimer(o.getCorruptionTimer());setEnergy(o.getEnergy());setTrust(o.getTrust());setAwakened(o.hasAwakened());setShadowFormActive(o.isShadowFormActive());}
 public CompoundTag save(){CompoundTag t=new CompoundTag();t.putString("Heritage",heritage.serializedName());t.putBoolean("HeritageChosen",heritageChosen);t.putInt("AwakeningStage",stage);t.putInt("AwakeningTimer",awakeningTimer);t.putInt("AwakeningDelay",awakeningDelay);t.putInt("CorruptionTimer",corruptionTimer);t.putFloat("Energy",energy);t.putFloat("Trust",trust);t.putBoolean("Awakened",awakened);t.putBoolean("ShadowFormActive",shadowFormActive);return t;}
 public void load(CompoundTag t){setHeritage(Heritage.fromId(t.getString("Heritage")));setHeritageChosen(t.getBoolean("HeritageChosen"));setAwakeningStage(t.getInt("AwakeningStage"));setAwakeningTimer(t.getInt("AwakeningTimer"));setAwakeningDelay(t.getInt("AwakeningDelay"));setCorruptionTimer(t.getInt("CorruptionTimer"));setEnergy(t.getFloat("Energy"));setTrust(t.getFloat("Trust"));setAwakened(t.getBoolean("Awakened"));setShadowFormActive(t.getBoolean("ShadowFormActive"));}
}
