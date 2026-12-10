public class BasicBoots implements Boots {
    private String itemName;
    private int enhanceLevel;
    private double speedBonus;

    /**
     * Constructs a new BasicBoots with enhancement level 0.
     *
     * @param itemName   the name of these boots (must not be null)
     * @param speedBonus the initial speed bonus provided by these boots (must be >= 0)
     * @effects initializes a new BasicBoots instance with the given name, initial speed bonus, and enhancement level 0
     */
    public BasicBoots(String itemName, double speedBonus) {
        this.itemName = itemName;
        this.speedBonus = speedBonus;
        this.enhanceLevel = 0;
    }

    /**
     * Gets the name of these boots.
     *
     * @return the name of these boots
     * @effects none
     */
    @Override
    public String getItemName() {
        return itemName;
    }

    /**
     * Gets the current enhancement level of these boots.
     *
     * @return current enhancement level (0 or greater)
     * @effects none
     */
    @Override
    public int getEnhanceLevel() {
        return enhanceLevel;
    }

    /**
     * Upgrades these boots by increasing their enhancement level by 1 and their speed bonus by 3.0.
     *
     * @effects increments enhancement level by 1, increases speed bonus by 3.0,
     *          and prints an enhancement message to standard output
     */
    @Override
    public void enhance() {
        enhanceLevel++;
        speedBonus += 3.0;
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    /**
     * Checks whether the given character can equip these boots.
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
     * Gets the current speed bonus provided by these boots.
     *
     * @return current speed bonus value
     * @effects none
     */
    @Override
    public double getSpeedBonus() {
        return speedBonus;
    }
}