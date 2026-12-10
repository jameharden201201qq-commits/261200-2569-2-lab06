public abstract class AbstractCharacter implements RPGCharacter {
    protected String name;
    protected int level;
    protected double maxHp;
    protected double currentHp;
    protected double maxDef;
    protected double currentDef;
    protected double criticalRate;
    protected double criticalResistance;
    protected double speed;
    protected boolean frontRow;

    protected MainWeapon weapon;
    protected Armor armor;
    protected Boots boots;
    protected Helmet helmet;
    protected Amulet amulet;

    /**
     * Constructs a new character at level 1 with full initial HP and defense, and no equipped items.
     *
     * @param name               the character's name (must not be null)
     * @param maxHp              base maximum HP (must be > 0)
     * @param maxDef             base maximum defense (must be >= 0)
     * @param criticalRate       base critical hit rate in range [0.0, 1.0]
     * @param criticalResistance base critical resistance in range [0.0, 1.0]
     * @param speed              base speed stat (must be >= 0)
     * @param frontRow           true if positioned in the front row, false otherwise
     * @effects initializes a new AbstractCharacter instance with the given attributes
     */
    public AbstractCharacter(String name, double maxHp, double maxDef, double criticalRate, double criticalResistance, double speed, boolean frontRow) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.maxDef = maxDef;
        this.currentDef = maxDef;
        this.criticalRate = criticalRate;
        this.criticalResistance = criticalResistance;
        this.speed = speed;
        this.level = 1;
        this.frontRow = frontRow;
    }

    /**
     * Gets the character's name.
     *
     * @return the name of this character
     * @effects none
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Gets the character's current level.
     *
     * @return the current level of this character
     * @effects none
     */
    @Override
    public int getLevel() {
        return level;
    }

    /**
     * Gets the total maximum HP of this character, including any bonus HP from equipped armor.
     *
     * @return base maximum HP plus equipped armor's bonus HP (or base maximum HP if no armor is equipped)
     * @effects none
     */
    @Override
    public double getMaxHP() {
        double bonusHp = 0;
        if (armor != null) {
            bonusHp = armor.getBonusHp();
        }
        return maxHp + bonusHp;
    }

    /**
     * Gets the character's current HP.
     *
     * @return current HP value
     * @effects none
     */
    @Override
    public double getCurrentHP() {
        return currentHp;
    }

    /**
     * Gets the total maximum defense of this character, including any bonus defense from equipped armor.
     *
     * @return base maximum defense plus equipped armor's bonus defense (or base maximum defense if no armor is equipped)
     * @effects none
     */
    @Override
    public double getMaxDefense() {
        double bonusDef = 0;
        if (armor != null) {
            bonusDef = armor.getBonusDef();
        }
        return maxDef + bonusDef;
    }

    /**
     * Gets the character's current defense.
     *
     * @return current defense value
     * @effects none
     */
    @Override
    public double getCurrentDefense() {
        return currentDef;
    }

    /**
     * Gets the character's effective critical hit rate, capped at 1.0.
     *
     * @return the sum of base critical rate and equipped helmet's critical bonus, clamped to at most 1.0
     * @effects none
     */
    @Override
    public double getCriticalRate() {
        double bonusCrit = 0;
        if (helmet != null) {
            bonusCrit = helmet.getBonusCritRate();
        }
        return Math.min(1.0, criticalRate + bonusCrit);
    }

    /**
     * Gets the character's effective critical resistance, capped at 1.0.
     *
     * @return the sum of base critical resistance and equipped armor's critical resistance bonus, clamped to at most 1.0
     * @effects none
     */
    @Override
    public double getCriticalResistance() {
        double bonusCritRes = 0;
        if (armor != null) {
            bonusCritRes = armor.getBonusCritResistance();
        }
        return Math.min(1.0, criticalResistance + bonusCritRes);
    }

    /**
     * Gets the character's total speed, including any bonus speed from equipped boots.
     *
     * @return base speed plus equipped boots' speed bonus (or base speed if no boots are equipped)
     * @effects none
     */
    @Override
    public double getSpeed() {
        double bonusSpeed = 0;
        if (boots != null) {
            bonusSpeed = boots.getSpeedBonus();
        }
        return speed + bonusSpeed;
    }

    /**
     * Checks whether this character is positioned in the front row.
     *
     * @return true if this character is in the front row, false otherwise
     * @effects none
     */
    @Override
    public boolean isFrontRow() {
        return frontRow;
    }

    /**
     * Equips the given equipment item into its corresponding equipment slot if this character is eligible to equip it.
     *
     * @param item the equipment to equip (must not be null)
     * @effects if item can be equipped by this character, replaces any existing equipment in the matching slot with item;
     *          otherwise, prints a failure message to standard output and leaves equipment unchanged
     */
    @Override
    public void equip(Equipment item) {
        if (!item.canEquip(this)) {
            System.out.println(name + " cannot equip " + item.getItemName());
            return;
        }
        if (item instanceof MainWeapon) {
            this.weapon = (MainWeapon) item;
        } else if (item instanceof Armor) {
            this.armor = (Armor) item;
        } else if (item instanceof Helmet) {
            this.helmet = (Helmet) item;
        } else if (item instanceof Boots) {
            this.boots = (Boots) item;
        } else if (item instanceof Amulet) {
            this.amulet = (Amulet) item;
        }
    }

    /**
     * Unequips the currently equipped main weapon.
     *
     * @effects sets the equipped main weapon to null
     */
    @Override
    public void unequipWeapon() { this.weapon = null; }

    /**
     * Unequips the currently equipped armor.
     *
     * @effects sets the equipped armor to null
     */
    @Override
    public void unequipArmor() { this.armor = null; }

    /**
     * Unequips the currently equipped helmet.
     *
     * @effects sets the equipped helmet to null
     */
    @Override
    public void unequipHelmet() { this.helmet = null; }

    /**
     * Unequips the currently equipped boots.
     *
     * @effects sets the equipped boots to null
     */
    @Override
    public void unequipBoots() { this.boots = null; }

    /**
     * Unequips the currently equipped amulet.
     *
     * @effects sets the equipped amulet to null
     */
    @Override
    public void unequipAmulet() { this.amulet = null; }

    /**
     * Gets the currently equipped main weapon.
     *
     * @return the equipped MainWeapon, or null if none is equipped
     * @effects none
     */
    @Override
    public MainWeapon getEquippedWeapon() { return weapon; }

    /**
     * Gets the currently equipped armor.
     *
     * @return the equipped Armor, or null if none is equipped
     * @effects none
     */
    @Override
    public Armor getEquippedArmor() { return armor; }

    /**
     * Gets the currently equipped helmet.
     *
     * @return the equipped Helmet, or null if none is equipped
     * @effects none
     */
    @Override
    public Helmet getEquippedHelmet() { return helmet; }

    /**
     * Gets the currently equipped boots.
     *
     * @return the equipped Boots, or null if none is equipped
     * @effects none
     */
    @Override
    public Boots getEquippedBoots() { return boots; }

    /**
     * Gets the currently equipped amulet.
     *
     * @return the equipped Amulet, or null if none is equipped
     * @effects none
     */
    @Override
    public Amulet getEquippedAmulet() { return amulet; }

    /**
     * Checks whether the given character can be targeted.
     *
     * @param target the RPGCharacter to check (can be null)
     * @return true if and only if target is not null and target's current HP is greater than 0
     * @effects none
     */
    @Override
    public boolean canTarget(RPGCharacter target) {
        return target != null && target.getCurrentHP() > 0;
    }

    /**
     * Calculates the positional damage multiplier when this character attacks the specified target.
     *
     * @param target the target RPGCharacter (must not be null)
     * @return 0.5 if this character is in the front row and target is not in the front row; 1.0 otherwise
     * @effects none
     */
    @Override
    public double calculateDamageMultiplier(RPGCharacter target) {
        if (this.isFrontRow() && !target.isFrontRow()) {
            return 0.5;
        }
        return 1.0;
    }

    /**
     * Applies incoming damage to this character after armor mitigation and defense reduction.
     * The resulting damage taken is at least 1.0, and current HP will not drop below 0.0.
     *
     * @param damage the raw incoming damage amount (must be >= 0)
     * @effects reduces this character's current HP by the final calculated damage (clamped at 0.0)
     *          and prints the damage taken and updated HP status to standard output
     */
    public void receiveDamage(double damage) {
        double mitigated = (armor != null) ? armor.mitigateDamage(damage) : damage;
        double finalDamage = Math.max(1.0, mitigated - currentDef);
        currentHp = Math.max(0.0, currentHp - finalDamage);
        System.out.println(name + " took " + finalDamage + " damage! (HP: " + currentHp + "/" + getMaxHP() + ")");
    }

    /**
     * Restores this character's current HP by the specified amount, capped at total maximum HP.
     *
     * @param amount the amount of HP to recover (must be >= 0)
     * @effects increases this character's current HP up to getMaxHP()
     *          and prints the recovered amount and updated HP status to standard output
     */
    public void heal(double amount) {
        currentHp = Math.min(getMaxHP(), currentHp + amount);
        System.out.println(name + " recovered " + amount + " HP! (HP: " + currentHp + "/" + getMaxHP() + ")");
    }

    /**
     * Modifies this character's current defense by the specified delta, ensuring it does not drop below 0.0.
     *
     * @param amount the change in defense (positive to increase, negative to decrease)
     * @effects updates this character's current defense, clamped to at least 0.0
     */
    public void modifyDefense(double amount) {
        currentDef = Math.max(0.0, currentDef + amount);
    }
}