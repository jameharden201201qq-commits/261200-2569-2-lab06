public interface Fighter extends MeleeCharacter {
    double getPhysicalAttack();
    void heavySlash(RPGCharacter target);
    void battleCry();
}