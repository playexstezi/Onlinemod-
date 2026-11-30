package ru.playexstezi.umbra.capability;
import net.minecraft.core.Direction; import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability; import net.minecraftforge.common.capabilities.CapabilityManager; import net.minecraftforge.common.capabilities.CapabilityToken; import net.minecraftforge.common.capabilities.ICapabilitySerializable; import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull; import org.jetbrains.annotations.Nullable;
public final class ShadowDataProvider implements ICapabilitySerializable<CompoundTag> {
 public static final Capability<ShadowData> CAPABILITY=CapabilityManager.get(new CapabilityToken<>(){});
 private final ShadowDataImpl data=new ShadowDataImpl(); private final LazyOptional<ShadowData> optional=LazyOptional.of(()->data);
 @Override public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> c,@Nullable Direction side){return c==CAPABILITY?optional.cast():LazyOptional.empty();}
 public CompoundTag serializeNBT(){return data.save();} public void deserializeNBT(CompoundTag t){data.load(t);} public void invalidate(){optional.invalidate();}
}
