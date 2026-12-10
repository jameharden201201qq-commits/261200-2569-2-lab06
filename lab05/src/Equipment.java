public interface Equipment extends Enhanceable {
    String getItemName();
    boolean canEquip(RPGCharacter wearer);
}