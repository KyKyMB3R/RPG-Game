package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Game {

    protected Boss boss;
    protected BattleResult battleResult = null;
    protected int round = 0;
    protected int hitsInRound;

    List<Hero> party = new ArrayList<>();

    public void addToParty(Hero... hero) {
        party.addAll(Arrays.asList(hero));
    }

    public void createBoss(int hp, int attack) {
        boss = new Boss(hp, attack);
    }

    public BattleResult gameResult(int valueRounds) { // бой по прописанным правилам и проверка результата боя
        if(valueRounds <= 0) throw new IllegalArgumentException("Отрицательное количество раундов");
        while (battleResult == null) {

            party.stream()
                    .filter(hero -> hero instanceof MagicAttack)          //маги первые
                    .map(hero -> (MagicAttack) hero)
                    .forEach(magicHero -> magicHero.useMagic(boss, party));

            party.stream()
                    .filter(hero -> hero instanceof RangedAttack)         //ренжевики вторые
                    .map(hero -> (RangedAttack) hero)
                    .forEach(rangedHero -> rangedHero.useRanged(boss));

            party.stream()
                    .filter(hero -> hero instanceof MeleeAttack)            //ближняки ласт
                    .map(hero -> (MeleeAttack) hero)
                    .forEach(meleeHero -> meleeHero.useMelee(boss));

            boss.attack(party);
            boss.takeStackDamage();
            round++;
            battleResult = gameRules(valueRounds);

        }
        return battleResult;
    }

    public BattleResult getBattleResult() {
        return battleResult;
    }

    public Boss getBoss() {
        return boss;
    }

    public List<Hero> getParty() {
        return party;
    }

    public BattleResult gameRules(int valueRounds) {

        battleResult = null;

        if (boss.getHealth() <= 0) {
            battleResult = BattleResult.WIN;
        } else if (!party.getLast().isAlive()) {
            battleResult = BattleResult.LOSE_DEFEAT;
        } else if (round == valueRounds) {
            battleResult = BattleResult.LOSE_ROUNDS;
        }

        return battleResult;
    }
}
