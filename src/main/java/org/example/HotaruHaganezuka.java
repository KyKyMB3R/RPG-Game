package org.example;

import java.util.List;

public class HotaruHaganezuka extends Hero implements MeleeAttack, RangedAttack, MagicAttack {
    protected boolean hasAnvil = true;
    protected int sharpness = 1;
    protected final int damageBySword = 10;
    protected final int damageByAnvil = 50;

    public int getSharpness() {
        return sharpness;
    }

    public HotaruHaganezuka() {
        super(25, "Кузнец(из крд)");
    }

    @Override
    public void useMelee(Boss boss) {
        if (!isAlive) return;
        boss.takeDamage((sharpness * damageBySword) + bonusDamage);
        sharpness++;
    }

    @Override
    public void useRanged(Boss boss) {
        if (!isAlive) return;
        if (hasAnvil) boss.takeDamage(damageByAnvil + bonusDamage);
        this.hasAnvil = false;
    }


    @Override
    public void useMagic(Boss boss, List<Hero> party) {
        if (!isAlive) return;

        boss.addWeaknessStack(1);

    }
}
