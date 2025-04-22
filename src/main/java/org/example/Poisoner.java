package org.example;

import java.util.List;

public class Poisoner extends Hero implements MagicAttack, RangedAttack{
    public Poisoner() {
        super(40, "Зельевар");
    }

    @Override
    public void useMagic(Boss boss, List<Hero> party) {
    if(!isAlive) return;

    boss.addPoisonStack(1);

    }

    @Override
    public void useRanged(Boss boss) {
        if(!isAlive) return;

        boss.takeDamage(bonusDamage+10);
    }
}
