public class Archer extends AbstractCharacter implements Marksman {
    private int ammoCount;
    private int maxAmmo;
    private double critPenetration;

    /**
     * Constructs a new back-row Archer character at level 1 with default base stats
     * (750.0 HP, 30.0 defense, 0.30 critical rate, 0.05 critical resistance, 80.0 speed),
     * 10/10 ammo capacity, and 0.25 critical penetration.
     *
     * @param name the character's name (must not be null)
     * @effects initializes a new Archer instance with default Archer attributes and full ammunition
     */
    public Archer(String name) {
        super(name, 750.0, 30.0, 0.30, 0.05, 80.0, false);
        this.maxAmmo = 10;
        this.ammoCount = 10;
        this.critPenetration = 0.25;
    }

    /**
     * Advances this Archer to the next level, permanently increasing base stats and fully restoring HP and defense.
     *
     * @effects increments level by 1; increases base max HP by 80, base max defense by 5, base speed by 10,
     *          base critical rate by 0.02 (capped at 1.0), and critical penetration by 0.02 (capped at 1.0);
     *          restores current HP and current defense to their new maximums;
     *          prints a level-up message to standard output
     */
    @Override
    public void levelUp() {
        level++;
        maxHp += 80;
        maxDef += 5;
        speed += 10;
        criticalRate = Math.min(1.0, criticalRate + 0.02);
        critPenetration = Math.min(1.0, critPenetration + 0.02);
        currentHp = getMaxHP();
        currentDef = getMaxDefense();
        System.out.println(name + " leveled up to Lv." + level + "!");
    }

    /**
     * Gets the current number of arrows remaining in this Archer's quiver.
     *
     * @return current ammunition count
     * @effects none
     */
    @Override
    public int getAmmoCount() {
        return ammoCount;
    }

    /**
     * Gets this Archer's critical penetration value.
     *
     * @return current critical penetration in range [0.0, 1.0]
     * @effects none
     */
    @Override
    public double getCritPenetration() {
        return critPenetration;
    }

    /**
     * Checks whether this Archer has a clear line of sight to the specified target.
     *
     * @param target the RPGCharacter to check (can be null)
     * @return true if and only if target is targetable (not null and current HP > 0)
     * @effects none
     */
    @Override
    public boolean hasClearLineOfSight(RPGCharacter target) {
        return canTarget(target);
    }

    /**
     * Performs a high-damage snipe attack on a valid target if this Archer has a clear line of sight and available ammo.
     *
     * @param target the target RPGCharacter (can be null)
     * @effects if target cannot be targeted or there is no clear line of sight, does nothing;
     *          else if current ammo is 0 or less, prints an out-of-ammo message to standard output;
     *          otherwise, consumes 1 ammo, deals 2.2x weapon attack (or 2.2x 25.0 unarmed) modified by
     *          positional multiplier to target (if target is an AbstractCharacter), and prints an attack message
     */
    @Override
    public void snipe(RPGCharacter target) {
        if (!canTarget(target) || !hasClearLineOfSight(target)) return;
        if (ammoCount <= 0) {
            System.out.println(name + " is out of ammo! Needs to reload.");
            return;
        }
        ammoCount--;

        double weaponAtk;
        if (weapon != null) {
            weaponAtk = weapon.getBonusPhysicalAttack();
        } else {
            weaponAtk = 25.0;
        }

        double damage = (weaponAtk * 2.2) * calculateDamageMultiplier(target);
        System.out.println(name + " snipes " + target.getName() + "! (Ammo left: " + ammoCount + ")");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
    }

    /**
     * Checks whether the given character is eligible to equip Marksman-compatible gear.
     *
     * @param wearer the RPGCharacter to check (can be null)
     * @return true if and only if wearer is an instance of Marksman
     * @effects none
     */
    public boolean canEquip(RPGCharacter wearer) {
        return wearer instanceof Marksman;
    }

    /**
     * Refills this Archer's ammunition to maximum capacity.
     *
     * @effects restores current ammo count to maximum ammo capacity and prints a reload message to standard output
     */
    @Override
    public void reload() {
        ammoCount = maxAmmo;
        System.out.println(name + " reloaded quiver! (Ammo: " + ammoCount + "/" + maxAmmo + ")");
    }

    /**
     * Performs a basic ranged attack on a valid target, or automatically reloads if out of ammo.
     *
     * @param target the target RPGCharacter (can be null)
     * @effects if target cannot be targeted, does nothing;
     *          else if current ammo is 0 or less, reloads ammunition to maximum capacity without attacking;
     *          otherwise, consumes 1 ammo, deals weapon physical attack (or 20.0 unarmed) modified by
     *          positional multiplier to target (if target is an AbstractCharacter), triggers the equipped
     *          weapon's on-attack effect (if equipped), and prints an attack message to standard output
     */
    @Override
    public void basicAttack(RPGCharacter target) {
        if (!canTarget(target)) return;
        if (ammoCount <= 0) {
            reload();
            return;
        }
        ammoCount--;

        double weaponAtk;
        if (weapon != null) {
            weaponAtk = weapon.getBonusPhysicalAttack();
        } else {
            weaponAtk = 20.0;
        }

        double damage = weaponAtk * calculateDamageMultiplier(target);
        System.out.println(name + " shoots an arrow at " + target.getName() + "! (Ammo left: " + ammoCount + ")");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
        if (weapon != null) {
            weapon.onAttackEffect(this, target);
        }
    }
}