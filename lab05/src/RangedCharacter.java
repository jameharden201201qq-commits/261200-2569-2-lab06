public interface RangedCharacter extends RPGCharacter {
    double getCritPenetration();
    boolean hasClearLineOfSight(RPGCharacter target);
}