package org.example;

import java.util.stream.IntStream;

public class Archer extends Hero implements RangedAttack {
    public Archer() {
        super(50, "Лучник");
    }

    @Override
    public void useRanged(Boss boss) {
        if(!isAlive) return;

        int baseArrowDamage = 10;
        int bonus = getBonusDamage();

        IntStream.range(0, 3)
                .map(i -> {
                    int damage = baseArrowDamage;
                    if (i == 0 && bonus > 0) {
                        damage += bonus;
                        clearBonusDamage();
                    }
                    boss.takeDamage(damage);
                    return damage;
                })
                .sum();
    }
}