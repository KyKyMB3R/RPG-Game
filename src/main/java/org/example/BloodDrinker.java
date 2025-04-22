package org.example;

import java.util.List;

public class BloodDrinker extends Hero implements MagicAttack, MeleeAttack {
    public BloodDrinker() {
        super(20, "Кровопийца");
    }

    @Override
    public void useMagic(Boss boss, List<Hero> party) {
        if (!isAlive) return;
        party.stream()
                .filter(hero -> hero != this && isAlive())
                .findFirst()
                .ifPresent(firstHero -> {
                    if(firstHero.getHealth() == 1) {
                        firstHero.addBonusDamage(1);
                    } else {
                        int wound = firstHero.getHealth() / 2;
                        firstHero.takeDamage(wound);
                        firstHero.addBonusDamage(1);
                    }
                });
    }

    @Override
    public void useMelee(Boss boss) {
        if (!isAlive) return;
    int damage = 40;
    this.takeDamage(5);
    int totalDamage = damage + this.getBonusDamage();
    boss.takeDamage(totalDamage);

    }
}
