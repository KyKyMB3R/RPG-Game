package org.example.hero;

import org.example.attack.MagicAttack;

import java.util.List;

public class Support extends Hero implements MagicAttack {

    public Support() {
        super(30, "Саппорт");
    }

    @Override
    public void useMagic(Boss boss, List<Hero> party) {
        if (!isAlive) return;
        party.stream()
                .filter(hero -> hero != this && isAlive())
                .forEach(hero -> hero.heal(10));
    }
}
