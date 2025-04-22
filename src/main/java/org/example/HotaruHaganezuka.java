package org.example;

import java.util.List;

public class HotaruHaganezuka extends Hero implements MeleeAttack, RangedAttack, MagicAttack{
    protected boolean anvil = true;
    protected int sharpness = 1;

    public int getSharpness() {
        return sharpness;
    }

    public HotaruHaganezuka() {
        super(25, "Кузнец(из крд)");
    }

    @Override
    public void useMelee(Boss boss) {
        if(!isAlive) return;
        boss.takeDamage((sharpness*10)+bonusDamage);
        sharpness++;
    }

    @Override
    public void useRanged(Boss boss) {
        if(!isAlive) return;
        if(anvil) boss.takeDamage(50+bonusDamage);
        this.anvil = false;
    }


    @Override
    public void useMagic(Boss boss, List<Hero> party) {
    if(!isAlive) return;

    boss.addWeaknessStack(1);

    }
}
