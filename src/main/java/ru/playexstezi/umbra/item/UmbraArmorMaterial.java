package ru.playexstezi.umbra.item;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
public enum UmbraArmorMaterial implements ArmorMaterial {
 SHADOW;
 @Override public int getDurabilityForType(ArmorItem.Type type){return switch(type){case HELMET->407;case CHESTPLATE->592;case LEGGINGS->555;case BOOTS->481;};}
 @Override public int getDefenseForType(ArmorItem.Type type){return switch(type){case HELMET->3;case CHESTPLATE->8;case LEGGINGS->6;case BOOTS->3;};}
 @Override public int getEnchantmentValue(){return 18;}
 @Override public net.minecraft.sounds.SoundEvent getEquipSound(){return SoundEvents.ARMOR_EQUIP_NETHERITE;}
 @Override public Ingredient getRepairIngredient(){return Ingredient.EMPTY;}
 @Override public String getName(){return "umbra:living_shadow";}
 @Override public float getToughness(){return 2.5F;}
 @Override public float getKnockbackResistance(){return 0.1F;}
}