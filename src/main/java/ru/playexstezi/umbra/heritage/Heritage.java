package ru.playexstezi.umbra.heritage;
public enum Heritage {
 NONE, ABSORPTION, MOVEMENT, CREATION, DISTORTION, NULL;
 public static Heritage fromId(String id) { if (id == null || id.isBlank()) return NONE; try { return valueOf(id.toUpperCase(java.util.Locale.ROOT)); } catch (IllegalArgumentException ignored) { return NONE; } }
 public String serializedName() { return name().toLowerCase(java.util.Locale.ROOT); }
}
