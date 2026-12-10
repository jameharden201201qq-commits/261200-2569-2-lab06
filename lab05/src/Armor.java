public interface Armor extends Equipment {
    double getBonusHp();
    double getBonusDef();
    double getBonusCritResistance();
    double mitigateDamage(double incomingDamage);
}