public class BasicWeapon implements MainWeapon {
    private String itemName;
    private int enhanceLevel;
    private double bonusPhysicalAttack;
    private double bonusHealPower;

    /**
     * Constructs a new BasicWeapon with enhancement level 0.
     *
     * @param itemName            the name of this weapon (must not be null)
     * @param bonusPhysicalAttack the initial bonus physical attack provided by this weapon (must be >= 0)
     * @param bonusHealPower      the initial bonus heal power provided by this weapon (must be >= 0)
     * @effects initializes a new BasicWeapon instance with the given name, initial stats, and enhancement level 0
     */
    public BasicWeapon(String itemName, double bonusPhysicalAttack, double bonusHealPower) {
        this.itemName = itemName;
        this.bonusPhysicalAttack = bonusPhysicalAttack;
        this.bonusHealPower = bonusHealPower;
        this.enhanceLevel = 0;
    }

    /**
     * Gets the name of this weapon.
     *
     * @return the name of this weapon
     * @effects none
     */
    @Override
    public String getItemName() {
        return itemName;
    }

    /**
     * Gets the current enhancement level of this weapon.
     *
     * @return current enhancement level (0 or greater)
     * @effects none
     */
    @Override
    public int getEnhanceLevel() {
        return enhanceLevel;
    }

    /**
     * Upgrades this weapon by increasing its enhancement level by 1, bonus physical attack by 10.0,
     * and bonus heal power by 10.0.
     *
     * @effects increments enhancement level by 1, increases bonus physical attack by 10.0,
     *          increases bonus heal power by 10.0, and prints an enhancement message to standard output
     */
    @Override
    public void enhance() {
        enhanceLevel++;
        bonusPhysicalAttack += 10.0;
        bonusHealPower += 10.0;
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    /**
     * Checks whether the given character can equip this weapon.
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
     * Gets the current bonus physical attack provided by this weapon.
     *
     * @return current bonus physical attack value
     * @effects none
     */
    @Override
    public double getBonusPhysicalAttack() {
        return bonusPhysicalAttack;
    }

    /**
     * Gets the current bonus heal power provided by this weapon.
     *
     * @return current bonus heal power value
     * @effects none
     */
    @Override
    public double getBonusHealPower() {
        return bonusHealPower;
    }

    /**
     * Triggers this weapon's special on-attack effect when an attack is performed.
     *
     * @param attacker the character performing the attack (can be null)
     * @param target   the character receiving the attack (can be null)
     * @effects if this weapon's enhancement level is 3 or higher, prints an aura message to standard output;
     *          otherwise, does nothing
     */
    @Override
    public void onAttackEffect(RPGCharacter attacker, RPGCharacter target) {
        if (enhanceLevel >= 3) {
            System.out.println(itemName + " emits a sharp aura!");
        }
    }
}