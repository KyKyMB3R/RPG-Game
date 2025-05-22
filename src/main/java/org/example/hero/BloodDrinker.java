package org.example.hero;

import org.example.attack.MagicAttack;
import org.example.attack.MeleeAttack;

import java.util.List;

public class BloodDrinker extends Hero implements MagicAttack, MeleeAttack {
    public BloodDrinker() {
        super(20, "Кровопийца");
    }
    final static int MELEE_DAMAGE = 5;

    @Override
    public void useMagic(Boss boss, List<Hero> party) {

        party.stream()
                .filter(hero -> hero != this && isAlive())
                .findFirst()
                .ifPresent(firstHero -> {
                    if(firstHero.getHealth() == 1) {
                        firstHero.addBonusDamage(1);
                    } else {
                        int wound = firstHero.getHealth() / 2;
                        firstHero.takeDamage(wound);
                        firstHero.addBonusDamage(wound);
                    }
                });
    }

    @Override
    public void useMelee(Boss boss) {
    this.takeDamage(5);
    boss.takeDamage(MELEE_DAMAGE, this.getBonusDamage());

    }
}
