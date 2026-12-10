public class BasicAmulet implements Amulet {
    private String itemName;
    private int enhanceLevel;
    private double bonusStat;

    /**
     * Constructs a new BasicAmulet with enhancement level 0.
     *
     * @param itemName  the name of this amulet (must not be null)
     * @param bonusStat the initial bonus stat provided by this amulet (must be >= 0)
     * @effects initializes a new BasicAmulet instance with the given name, initial bonus stat, and enhancement level 0
     */
    public BasicAmulet(String itemName, double bonusStat) {
        this.itemName = itemName;
        this.bonusStat = bonusStat;
        this.enhanceLevel = 0;
    }

    /**
     * Gets the name of this amulet.
     *
     * @return the name of this amulet
     * @effects none
     */
    @Override
    public String getItemName() {
        return itemName;
    }

    /**
     * Gets the current enhancement level of this amulet.
     *
     * @return current enhancement level (0 or greater)
     * @effects none
     */
    @Override
    public int getEnhanceLevel() {
        return enhanceLevel;
    }

    /**
     * Upgrades this amulet by increasing its enhancement level by 1 and its bonus stat by 5.0.
     *
     * @effects increments enhancement level by 1, increases bonus stat by 5.0,
     *          and prints an enhancement message to standard output
     */
    @Override
    public void enhance() {
        enhanceLevel++;
        bonusStat += 5.0;
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    /**
     * Checks whether the given character can equip this amulet.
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
     * Gets the current bonus stat provided by this amulet.
     *
     * @return current bonus stat value
     * @effects none
     */
    @Override
    public double getBonusStat() {
        return bonusStat;
    }
}