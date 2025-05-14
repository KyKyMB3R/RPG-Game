package org.example.hero;

import org.example.attack.MeleeAttack;
import org.example.attack.RangedAttack;

public class Spearman extends Hero implements MeleeAttack, RangedAttack {
    public Spearman() {
        super(40, "Копьеносец");
    }

    final static int BASE_SPEAR_DAMAGE = 15;

    @Override
    public void useMelee(Boss boss) {
        if (!isAlive) return;

        boss.addBleedingStacks(1);
    }

    @Override
    public void useRanged(Boss boss) {
        if (!isAlive) return;

        boss.takeDamage(BASE_SPEAR_DAMAGE, bonusDamage);
    }
}
