import java.util.List;

public interface Support extends RangedCharacter {
    double getCurrentMP();
    double getMaxMP();
    double getHealPower();
    boolean hasEnoughMP(double manaCost);

    void healTarget(RPGCharacter ally);
    void healParty(List<RPGCharacter> allies);
    void buffDefense(RPGCharacter ally, double bonusDefense);
    void cleanse(RPGCharacter ally);
    void weakenTarget(RPGCharacter target);
    void meditate();
}