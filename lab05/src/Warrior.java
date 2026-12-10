public class Warrior extends AbstractCharacter implements Fighter {
    private double physicalAttack;

    /**
     * Constructs a new front-row Warrior character at level 1 with default base stats
     * (950.0 HP, 50.0 defense, 0.15 critical rate, 0.10 critical resistance, 50.0 speed)
     * and 110.0 base physical attack.
     *
     * @param name the character's name (must not be null)
     * @effects initializes a new Warrior instance with default Warrior attributes
     */
    public Warrior(String name) {
        super(name, 950.0, 50.0, 0.15, 0.10, 50.0, true);
        this.physicalAttack = 110.0;
    }

    /**
     * Advances this Warrior to the next level, permanently increasing base stats and fully restoring HP and defense.
     *
     * @effects increments level by 1; increases base max HP by 130, base max defense by 12, base speed by 5,
     *          and base physical attack by 15; restores current HP and current defense to their new maximums;
     *          prints a level-up message to standard output
     */
    @Override
    public void levelUp() {
        level++;
        maxHp += 130;
        maxDef += 12;
        speed += 5;
        physicalAttack += 15;
        currentHp = getMaxHP();
        currentDef = getMaxDefense();
        System.out.println(name + " leveled up to Lv." + level + "!");
    }

    /**
     * Gets this Warrior's total physical attack, including any bonus physical attack from an equipped main weapon.
     *
     * @return base physical attack plus equipped weapon's bonus physical attack (or base physical attack if unarmed)
     * @effects none
     */
    @Override
    public double getPhysicalAttack() {
        double bonus = (weapon != null) ? weapon.getBonusPhysicalAttack() : 0.0;
        return physicalAttack + bonus;
    }

    /**
     * Performs a heavy slash attack on a valid target, dealing 1.8x total physical attack modified by positional multiplier.
     *
     * @param target the target RPGCharacter (can be null)
     * @effects if target cannot be targeted, does nothing;
     *          otherwise, deals (1.8 * getPhysicalAttack()) modified by positional multiplier to target,
     *          and prints an attack message to standard output
     */
    @Override
    public void heavySlash(RPGCharacter target) {
        if (!canTarget(target)) return;
        double damage = (getPhysicalAttack() * 1.8) * calculateDamageMultiplier(target);
        System.out.println(name + " unleashes Heavy Slash on " + target.getName() + "!");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
    }

    /**
     * Lets out a battle cry, increasing this Warrior's physical attack by 20.0.
     *
     * @effects increases physical attack by 20.0 and prints the updated physical attack to standard output
     */
    @Override
    public void battleCry() {
        physicalAttack += 20;
        System.out.println(name + " roars Battle Cry! Physical Attack increased to " + getPhysicalAttack());
    }

    /**
     * Charges toward the specified target if it is targetable.
     *
     * @param target the target RPGCharacter to engage (can be null)
     * @effects if target can be targeted, prints a charge message to standard output;
     *          otherwise, does nothing
     */
    @Override
    public void dashToTarget(RPGCharacter target) {
        if (canTarget(target)) {
            System.out.println(name + " charges aggressively at " + target.getName() + "!");
        }
    }

    /**
     * Checks whether the given character is eligible to equip Fighter-compatible gear.
     *
     * @param wearer the RPGCharacter to check (can be null)
     * @return true if and only if wearer is an instance of Fighter
     * @effects none
     */
    public boolean canEquip(RPGCharacter wearer) {
        return wearer instanceof Fighter;
    }

    /**
     * Enters a defensive guard stance, increasing current defense by 10.0.
     *
     * @effects increases current defense by 10.0 and prints a guard stance message to standard output
     */
    @Override
    public void guardStance() {
        modifyDefense(10);
        System.out.println(name + " enters Guard Stance! (+10 Defense)");
    }

    /**
     * Performs a basic melee slash on a valid target.
     *
     * @param target the target RPGCharacter (can be null)
     * @effects if target cannot be targeted, does nothing;
     *          otherwise, deals total physical attack modified by positional multiplier to target,
     *          triggers the equipped weapon's on-attack effect (if equipped),
     *          and prints an attack message to standard output
     */
    @Override
    public void basicAttack(RPGCharacter target) {
        if (!canTarget(target)) return;
        double damage = getPhysicalAttack() * calculateDamageMultiplier(target);
        System.out.println(name + " slashes " + target.getName() + "!");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
        if (weapon != null) {
            weapon.onAttackEffect(this, target);
        }
    }
}