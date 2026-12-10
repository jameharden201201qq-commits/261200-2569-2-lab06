public interface Marksman extends RangedCharacter {
    int getAmmoCount();
    void snipe(RPGCharacter target);
    void reload();
}