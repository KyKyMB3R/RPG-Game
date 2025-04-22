package org.example;

public class SigmaBoy extends Hero implements MeleeAttack{
    public SigmaBoy() {
        super(60, "Силач");
    }

    @Override
    public void useMelee(Boss boss) {
        if (!isAlive) return;

        boss.takeDamage(bonusDamage+(health/2));
    }
}
