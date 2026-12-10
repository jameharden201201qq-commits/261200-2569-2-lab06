public interface MainWeapon extends Equipment {
    double getBonusPhysicalAttack();
    double getBonusHealPower();
    void onAttackEffect(RPGCharacter attacker, RPGCharacter target);
}