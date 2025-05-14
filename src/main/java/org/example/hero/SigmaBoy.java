package org.example.hero;

import org.example.attack.MeleeAttack;

public class SigmaBoy extends Hero implements MeleeAttack {
    public SigmaBoy() {
        super(60, "Силач");
    }

    @Override
    public void useMelee(Boss boss) {
        if (!isAlive) return;
        int damage = getHealth()/2;
        boss.takeDamage(damage, bonusDamage);
    }
}
