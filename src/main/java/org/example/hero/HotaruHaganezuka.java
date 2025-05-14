package org.example.hero;

import org.example.attack.MagicAttack;
import org.example.attack.MeleeAttack;
import org.example.attack.RangedAttack;

import java.util.List;

public class HotaruHaganezuka extends Hero implements MeleeAttack, RangedAttack, MagicAttack {
    protected boolean hasAnvil = true;
    protected int sharpness = 1;
    protected final static int DAMAGE_BY_SWORD = 10;
    protected final int DAMAGE_BY_ANVIL = 50;

    public int getSharpness() {
        return sharpness;
    }

    public HotaruHaganezuka() {
        super(25, "Кузнец(из крд)");
    }

    @Override
    public void useMelee(Boss boss) {
        if (!isAlive) return;
        boss.takeDamage(sharpness * DAMAGE_BY_SWORD, bonusDamage);
        sharpness++;
    }

    @Override
    public void useRanged(Boss boss) {
        if (!isAlive) return;
        if (hasAnvil) boss.takeDamage(DAMAGE_BY_ANVIL, bonusDamage);
        this.hasAnvil = false;
    }


    @Override
    public void useMagic(Boss boss, List<Hero> party) {
        if (!isAlive) return;

        boss.addWeaknessStack(1);

    }
}
