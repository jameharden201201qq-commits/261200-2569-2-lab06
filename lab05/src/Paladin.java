import java.util.List;

public class Paladin extends AbstractCharacter implements Tank {
    private double blockChance;

    /**
     * Constructs a new front-row Paladin character at level 1 with default base stats
     * (1200.0 HP, 80.0 defense, 0.05 critical rate, 0.25 critical resistance, 35.0 speed)
     * and 0.20 block chance.
     *
     * @param name the character's name (must not be null)
     * @effects initializes a new Paladin instance with default Paladin attributes
     */
    public Paladin(String name) {
        super(name, 1200.0, 80.0, 0.05, 0.25, 35.0, true);
        this.blockChance = 0.20;
    }

    /**
     * Advances this Paladin to the next level, permanently increasing base stats and fully restoring HP and defense.
     *
     * @effects increments level by 1; increases base max HP by 200, base max defense by 20, base speed by 3,
     *          and block chance by 0.02 (capped at 0.75); restores current HP and current defense to their new maximums;
     *          prints a level-up message to standard output
     */
    @Override
    public void levelUp() {
        level++;
        maxHp += 200;
        maxDef += 20;
        speed += 3;
        blockChance = Math.min(0.75, blockChance + 0.02);
        currentHp = getMaxHP();
        currentDef = getMaxDefense();
        System.out.println(name + " leveled up to Lv." + level + "!");
    }

    /**
     * Gets this Paladin's current block chance.
     *
     * @return current block chance in range [0.0, 0.75]
     * @effects none
     */
    @Override
    public double getBlockChance() {
        return blockChance;
    }

    /**
     * Performs a taunt action to draw the attention of enemies.
     *
     * @param enemies the list of enemy characters (can be null)
     * @effects prints a taunt message to standard output
     */
    @Override
    public void taunt(List<RPGCharacter> enemies) {
        System.out.println(name + " uses Taunt to draw enemy attention!");
    }

    /**
     * Raises a shield wall, temporarily boosting this Paladin's current defense by 50% of total maximum defense.
     *
     * @effects increases current defense by 0.5 * getMaxDefense() and prints the updated defense to standard output
     */
    @Override
    public void shieldWall() {
        double bonus = getMaxDefense() * 0.5;
        modifyDefense(bonus);
        System.out.println(name + " raises Shield Wall! Defense increased to " + currentDef);
    }

    /**
     * Dashes forward to engage the specified target if it is targetable.
     *
     * @param target the target RPGCharacter to engage (can be null)
     * @effects if target can be targeted, prints a dash engagement message to standard output;
     *          otherwise, does nothing
     */
    @Override
    public void dashToTarget(RPGCharacter target) {
        if (canTarget(target)) {
            System.out.println(name + " dashes forward to engage " + target.getName() + "!");
        }
    }

    /**
     * Checks whether the given character is eligible to equip Tank-compatible gear.
     *
     * @param wearer the RPGCharacter to check (can be null)
     * @return true if and only if wearer is an instance of Tank
     * @effects none
     */
    public boolean canEquip(RPGCharacter wearer) {
        return wearer instanceof Tank;
    }

    /**
     * Enters a defensive guard stance, increasing current defense by 15.0.
     *
     * @effects increases current defense by 15.0 and prints a guard stance message to standard output
     */
    @Override
    public void guardStance() {
        modifyDefense(15);
        System.out.println(name + " enters Guard Stance! (+15 Defense)");
    }

    /**
     * Performs a basic melee shield strike on a valid target.
     *
     * @param target the target RPGCharacter (can be null)
     * @effects if target cannot be targeted, does nothing;
     *          otherwise, deals damage equal to (0.5 * getMaxDefense() + weapon physical attack, or 10.0 unarmed)
     *          modified by positional multiplier to target, triggers the equipped weapon's on-attack effect
     *          (if equipped), and prints an attack message to standard output
     */
    @Override
    public void basicAttack(RPGCharacter target) {
        if (!canTarget(target)) return;

        double weaponAtk;
        if (weapon != null) {
            weaponAtk = weapon.getBonusPhysicalAttack();
        } else {
            weaponAtk = 10.0;
        }

        double damage = (getMaxDefense() * 0.5 + weaponAtk) * calculateDamageMultiplier(target);
        System.out.println(name + " strikes " + target.getName() + " with a holy shield!");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
        if (weapon != null) {
            weapon.onAttackEffect(this, target);
        }
    }
}