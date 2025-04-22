package org.example;
import java.util.Random;
import java.util.stream.IntStream;

public class Assassin extends Hero implements RangedAttack, MeleeAttack{

    public Assassin() {
        super(30, "Ассасин");
    }


    @Override
    public void useMelee(Boss boss) {
        if(!isAlive) {
            return;
        }
        int bonus = getBonusDamage();

        // щас будет ролл типо видит босс тебя или нет видиот от 500 скрытности

        Random random = new Random();
        int randNum = random.nextInt(1000);
        if(500 <= randNum) {
            if(boss.getHealth() <= boss.maxHealth / 3){ //
                bonus += 30;
            }
            else {
                bonus += 15;
            }
        }

        boss.takeDamage(bonus+15); // 15 базовая атака
        clearBonusDamage();
    }


    @Override
    public void useRanged(Boss boss) {

    }
}
