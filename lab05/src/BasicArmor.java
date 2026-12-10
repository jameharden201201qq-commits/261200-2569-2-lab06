public class BasicArmor implements Armor {
    private String itemName;
    private int enhanceLevel;
    private double bonusHp;
    private double bonusDef;
    private double bonusCritResistance;

    /**
     * Constructs a new BasicArmor with enhancement level 0.
     *
     * @param itemName            the name of this armor (must not be null)
     * @param bonusHp             the initial bonus HP provided by this armor (must be >= 0)
     * @param bonusDef            the initial bonus defense provided by this armor (must be >= 0)
     * @param bonusCritResistance the initial bonus critical resistance in range [0.0, 1.0]
     * @effects initializes a new BasicArmor instance with the given stats and enhancement level 0
     */
    public BasicArmor(String itemName, double bonusHp, double bonusDef, double bonusCritResistance) {
        this.itemName = itemName;
        this.bonusHp = bonusHp;
        this.bonusDef = bonusDef;
        this.bonusCritResistance = bonusCritResistance;
        this.enhanceLevel = 0;
    }

    /**
     * Gets the name of this armor.
     *
     * @return the name of this armor
     * @effects none
     */
    @Override
    public String getItemName() {
        return itemName;
    }

    /**
     * Gets the current enhancement level of this armor.
     *
     * @return current enhancement level (0 or greater)
     * @effects none
     */
    @Override
    public int getEnhanceLevel() {
        return enhanceLevel;
    }

    /**
     * Upgrades this armor by increasing its enhancement level by 1, bonus HP by 50.0, and bonus defense by 5.0.
     *
     * @effects increments enhancement level by 1, increases bonus HP by 50.0, increases bonus defense by 5.0,
     *          and prints an enhancement message to standard output
     */
    @Override
    public void enhance() {
        enhanceLevel++;
        bonusHp += 50.0;
        bonusDef += 5.0;
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    /**
     * Checks whether the given character can equip this armor.
     *
     * @param wearer the RPGCharacter to check (can be null)
     * @return true if and only if wearer is not null
     * @effects none
     */
    @Override
    public boolean canEquip(RPGCharacter wearer) {
        return wearer != null;
    }

    /**
     * Gets the current bonus HP provided by this armor.
     *
     * @return current bonus HP value
     * @effects none
     */
    @Override
    public double getBonusHp() {
        return bonusHp;
    }

    /**
     * Gets the current bonus defense provided by this armor.
     *
     * @return current bonus defense value
     * @effects none
     */
    @Override
    public double getBonusDef() {
        return bonusDef;
    }

    /**
     * Gets the current bonus critical resistance provided by this armor.
     *
     * @return current bonus critical resistance value
     * @effects none
     */
    @Override
    public double getBonusCritResistance() {
        return bonusCritResistance;
    }

    /**
     * Reduces incoming damage by a flat amount equal to twice the current enhancement level, clamped at 0.0.
     *
     * @param incomingDamage the raw damage amount before armor mitigation (must be >= 0)
     * @return incomingDamage minus (2.0 * enhanceLevel), or 0.0 if the reduction exceeds or equals incomingDamage
     * @effects none
     */
    @Override
    public double mitigateDamage(double incomingDamage) {
        double reduction = enhanceLevel * 2.0;
        if (incomingDamage > reduction) {
            return incomingDamage - reduction;
        } else {
            return 0.0;
        }
    }
}