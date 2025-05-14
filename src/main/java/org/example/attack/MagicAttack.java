package org.example.attack;

import org.example.hero.Boss;
import org.example.hero.Hero;

import java.util.List;

public interface MagicAttack {
    void useMagic(Boss boss, List<Hero> party);
}
