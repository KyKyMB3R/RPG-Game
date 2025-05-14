package org.example.hero;

import org.example.attack.RangedAttack;

public class Archer extends Hero implements RangedAttack {
    public Archer() {
        super(50, "Лучник");
    }
    final static int BASE_ARROW_DAMAGE = 10;

    @Override
    public void useRanged(Boss boss) {
        if(!isAlive) return;

        int bonus = getBonusDamage();

        boss.takeDamage(BASE_ARROW_DAMAGE * 3, bonusDamage);


    }
}