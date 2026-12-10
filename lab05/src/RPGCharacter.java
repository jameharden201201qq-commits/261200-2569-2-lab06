public interface RPGCharacter extends CharacterLevelable {
    String getName();

    double getMaxHP();
    double getCurrentHP();
    double getMaxDefense();
    double getCurrentDefense();
    double getCriticalRate();
    double getCriticalResistance();
    double getSpeed();

    boolean isFrontRow();
    boolean canTarget(RPGCharacter target);
    double calculateDamageMultiplier(RPGCharacter target);
    void basicAttack(RPGCharacter target);

    void equip(Equipment item);
    void unequipWeapon();
    void unequipArmor();
    void unequipHelmet();
    void unequipBoots();
    void unequipAmulet();

    MainWeapon getEquippedWeapon();
    Armor getEquippedArmor();
    Helmet getEquippedHelmet();
    Boots getEquippedBoots();
    Amulet getEquippedAmulet();
}