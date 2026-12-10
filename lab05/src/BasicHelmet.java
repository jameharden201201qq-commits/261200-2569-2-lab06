public class BasicHelmet implements Helmet {
    private String itemName;
    private int enhanceLevel;
    private double bonusCritRate;

    /**
     * Constructs a new BasicHelmet with enhancement level 0.
     *
     * @param itemName      the name of this helmet (must not be null)
     * @param bonusCritRate the initial bonus critical rate in range [0.0, 1.0]
     * @effects initializes a new BasicHelmet instance with the given name, initial bonus critical rate,
     *          and enhancement level 0
     */
    public BasicHelmet(String itemName, double bonusCritRate) {
        this.itemName = itemName;
        this.bonusCritRate = bonusCritRate;
        this.enhanceLevel = 0;
    }

    /**
     * Gets the name of this helmet.
     *
     * @return the name of this helmet
     * @effects none
     */
    @Override
    public String getItemName() {
        return itemName;
    }

    /**
     * Gets the current enhancement level of this helmet.
     *
     * @return current enhancement level (0 or greater)
     * @effects none
     */
    @Override
    public int getEnhanceLevel() {
        return enhanceLevel;
    }

    /**
     * Upgrades this helmet by increasing its enhancement level by 1 and its bonus critical rate by 0.01 (capped at 1.0).
     *
     * @effects increments enhancement level by 1, increases bonus critical rate by 0.01 (clamped to at most 1.0),
     *          and prints an enhancement message to standard output
     */
    @Override
    public void enhance() {
        enhanceLevel++;
        bonusCritRate = Math.min(1.0, bonusCritRate + 0.01);
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    /**
     * Checks whether the given character can equip this helmet.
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
     * Gets the current bonus critical rate provided by this helmet.
     *
     * @return current bonus critical rate value
     * @effects none
     */
    @Override
    public double getBonusCritRate() {
        return bonusCritRate;
    }
}