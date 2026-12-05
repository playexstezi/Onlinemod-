package ru.playexstezi.umbra;
import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import ru.playexstezi.umbra.network.UmbraNetwork;
import ru.playexstezi.umbra.item.UmbraItems;
@Mod(Umbra.MOD_ID)
public final class Umbra {
 public static final String MOD_ID="umbra";
 public static final Logger LOGGER=LogUtils.getLogger();
 public Umbra(){UmbraItems.ITEMS.register(net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus());UmbraNetwork.register();LOGGER.info("UMBRA: Call of Ancestors is awakening.");}
}
