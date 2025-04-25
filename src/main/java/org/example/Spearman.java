package org.example;

public class Spearman extends Hero implements MeleeAttack, RangedAttack {
    public Spearman() {
        super(40, "Копьеносец");
    }

    @Override
    public void useMelee(Boss boss) {
        if (!isAlive) return;

        boss.addBleedingStacks(1);
    }

    @Override
    public void useRanged(Boss boss) {
        if (!isAlive) return;

        boss.takeDamage(bonusDamage + 15);
    }
}
