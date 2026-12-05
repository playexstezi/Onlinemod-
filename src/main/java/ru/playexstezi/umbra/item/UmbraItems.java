package ru.playexstezi.umbra.item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.playexstezi.umbra.Umbra;
public final class UmbraItems {
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,Umbra.MOD_ID);
 public static final RegistryObject<Item> SHADOW_HELMET=ITEMS.register("living_shadow_helmet",()->new ArmorItem(UmbraArmorMaterial.SHADOW,ArmorItem.Type.HELMET,new Item.Properties()));
 public static final RegistryObject<Item> SHADOW_CHESTPLATE=ITEMS.register("living_shadow_chestplate",()->new ArmorItem(UmbraArmorMaterial.SHADOW,ArmorItem.Type.CHESTPLATE,new Item.Properties()));
 public static final RegistryObject<Item> SHADOW_LEGGINGS=ITEMS.register("living_shadow_leggings",()->new ArmorItem(UmbraArmorMaterial.SHADOW,ArmorItem.Type.LEGGINGS,new Item.Properties()));
 public static final RegistryObject<Item> SHADOW_BOOTS=ITEMS.register("living_shadow_boots",()->new ArmorItem(UmbraArmorMaterial.SHADOW,ArmorItem.Type.BOOTS,new Item.Properties()));
 private UmbraItems(){}
}