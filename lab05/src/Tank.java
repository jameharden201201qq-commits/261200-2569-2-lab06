import java.util.List;

public interface Tank extends MeleeCharacter {
    double getBlockChance();
    void taunt(List<RPGCharacter> enemies);
    void shieldWall();
}