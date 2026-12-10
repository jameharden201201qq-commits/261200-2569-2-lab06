import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Paladin paladin = new Paladin("Arthur");
        Warrior warrior = new Warrior("Guts");
        Archer archer = new Archer("Legolas");

        List<RPGCharacter> party = new ArrayList<>();
        party.add(paladin);
        party.add(warrior);
        party.add(archer);

        printHeader("INITIAL CHARACTER STATS (LV.1)");
        printPartyStatus(party);

        printHeader("EQUIPMENT & ENHANCEMENT TEST");
        MainWeapon sword = new BasicWeapon("Sword", 45.0, 0.0);
        MainWeapon bow = new BasicWeapon("Bow", 55.0, 0.0);
        Armor armor = new BasicArmor("Armor", 300.0, 30.0, 0.10);
        Helmet helmet = new BasicHelmet("Helmet", 0.15);
        Boots boots = new BasicBoots("Boots", 20.0);
        Amulet amulet = new BasicAmulet("Amulet", 25.0);

        sword.enhance();
        sword.enhance();
        sword.enhance();

        paladin.equip(armor);
        warrior.equip(sword);
        archer.equip(bow);
        archer.equip(helmet);
        archer.equip(boots);
        archer.equip(amulet);

        System.out.println("\n[Stats After Equipping]");
        printPartyStatus(party);
        System.out.printf("Guts Total Physical Atk : %.1f%n", warrior.getPhysicalAttack());

        printHeader("LEVEL UP PROGRESSION TEST");
        for (RPGCharacter c : party) {
            c.levelUp();
        }
        System.out.println("\n[Stats After Level Up]");
        printPartyStatus(party);
        System.out.printf("Arthur Block Chance     : %.2f%%%n", paladin.getBlockChance() * 100);

        printHeader("COMBAT & SKILL SIMULATION (2 PARTIES)");
        Paladin enemyPaladin = new Paladin("Lancelot");
        Warrior enemyWarrior = new Warrior("Zodd");
        Archer enemyArcher = new Archer("Robin");

        List<RPGCharacter> enemies = new ArrayList<>();
        enemies.add(enemyPaladin);
        enemies.add(enemyWarrior);
        enemies.add(enemyArcher);

        System.out.println("\n[Enemy Party (No Gear, Lv.1)]");
        printPartyStatus(enemies);

        System.out.println("\n--- Turn 1: Party 1 Attacks ---");
        paladin.taunt(enemies);
        paladin.shieldWall();
        paladin.basicAttack(enemyWarrior);
        warrior.battleCry();
        warrior.heavySlash(enemyPaladin);
        archer.snipe(enemyArcher);

        System.out.println("\n--- Turn 2: Enemy Party Counterattacks ---");
        enemyWarrior.heavySlash(paladin);
        enemyArcher.snipe(warrior);
        enemyPaladin.basicAttack(warrior);

        System.out.println("\n--- Turn 3: Party 1 Follow-up ---");
        warrior.basicAttack(enemyArcher);
        archer.basicAttack(enemyWarrior);

        printHeader("POST-COMBAT SUMMARY");
        System.out.println("[Party 1]");
        printPartyStatus(party);
        System.out.println("\n[Enemy Party]");
        printPartyStatus(enemies);
    }

    private static void printHeader(String title) {
        System.out.println("\n==================================================");
        System.out.println("  " + title);
        System.out.println("==================================================");
    }

    private static void printPartyStatus(List<RPGCharacter> characters) {
        System.out.printf("%-10s | %-4s | %-15s | %-7s | %-6s | %-6s | %-5s%n",
                "Name", "Lv", "HP", "Def", "Speed", "Crit", "Row");
        System.out.println("-------------------------------------------------------------------");
        for (RPGCharacter c : characters) {
            String row;
            if (c.isFrontRow()) {
                row = "Front";
            } else {
                row = "Back";
            }
            String hpText = String.format("%.0f/%.0f", c.getCurrentHP(), c.getMaxHP());
            System.out.printf("%-10s | %-4d | %-15s | %-7.1f | %-6.1f | %-5.0f%% | %-5s%n",
                    c.getName(),
                    c.getLevel(),
                    hpText,
                    c.getCurrentDefense(),
                    c.getSpeed(),
                    c.getCriticalRate() * 100,
                    row);
        }
    }
}