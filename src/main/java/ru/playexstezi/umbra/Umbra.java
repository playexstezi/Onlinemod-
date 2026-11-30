package ru.playexstezi.umbra;
import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import ru.playexstezi.umbra.network.UmbraNetwork;
@Mod(Umbra.MOD_ID)
public final class Umbra {
 public static final String MOD_ID="umbra";
 public static final Logger LOGGER=LogUtils.getLogger();
 public Umbra(){UmbraNetwork.register();LOGGER.info("UMBRA: Call of Ancestors is awakening.");}
}
