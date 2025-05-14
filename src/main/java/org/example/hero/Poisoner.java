package org.example.hero;

import org.example.attack.MagicAttack;
import org.example.attack.RangedAttack;

import java.util.List;

public class Poisoner extends Hero implements MagicAttack, RangedAttack {
    final static int BASE_BOTTLE_DAMAGE = 15;

    public Poisoner() {
        super(40, "Зельевар");
    }

    @Override
    public void useMagic(Boss boss, List<Hero> party) {
        if (!isAlive) return;
        boss.addPoisonStack(1);
    }

    @Override
    public void useRanged(Boss boss) {
        if (!isAlive) return;

        boss.takeDamage(BASE_BOTTLE_DAMAGE, bonusDamage);
    }
}
