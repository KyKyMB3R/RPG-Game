import org.example.*;
import org.example.hero.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestBattleResult {
    @Test
    void testAllHero() {
        Game game = new Game();

        Hero arch = new Archer();
        Hero bloodDrinker = new BloodDrinker();
        Hero assassin = new Assassin();
        Hero support = new Support();
        Hero poisoner = new Poisoner();
        Hero hotaru = new HotaruHaganezuka();
        Hero sigma = new SigmaBoy();
        Hero spearman = new Spearman();

        game.addToParty(arch, bloodDrinker, assassin, support, sigma, spearman, poisoner, hotaru);

        game.createBoss(500000, 0);
        game.tackeGameResult(500);

        assertEquals(game.getBattleResult(), BattleResult.WIN);
    }

    @Test
    void testSupports() {
        Game game = new Game();


        Hero support1 = new Support();
        Hero support2 = new Support();
        Hero support3 = new Support();
        Hero support4 = new Support();


        game.addToParty(support1, support2, support3, support4);

        game.createBoss(500000, 0);
        game.tackeGameResult(5);

        assertEquals(game.getParty().get(0).getHealth(), 180);  // 4 саппорта 5 раундов. в раунде 30 хила на чела деф хп 30
    }

    @Test
    void testWeaknessStacks() {
        Game game = new Game();

        Hero superHero = new SuperHero();
        Hero hotaru = new HotaruHaganezuka();

        game.addToParty(superHero, hotaru);

        game.createBoss(500000, 0);
        game.tackeGameResult(50);

        assertEquals(game.getBoss().getWeaknessStacks(), 50);

    }

    @Test
    void testBleedingStuck() {
        Game game = new Game();

        Hero spearman = new Spearman();


        game.addToParty(spearman);

        game.createBoss(10000, 0);
        game.tackeGameResult(50);

        assertEquals(game.getBoss().getBleedingStacks(), 50);
        assertEquals(game.getBoss().getHealth(), 3125);
    }

    @Test
    void testHotaru1Round() {
        Game game = new Game();

        Hero hotaru = new HotaruHaganezuka();

        game.addToParty(hotaru);

        game.createBoss(10000, 0);
        game.tackeGameResult(1);

        assertEquals(game.getBoss().getHealth(), 9940); // 50 наковальня 10 с руки (0 стаков остроты)
        assertEquals(game.getBoss().getWeaknessStacks(), 1);
    }

    @Test
    void testHotaru2Round() {
        Game game = new Game();

        Hero hotaru = new HotaruHaganezuka();

        game.addToParty(hotaru);

        game.createBoss(10000, 0);
        game.tackeGameResult(2);

        assertEquals(game.getBoss().getHealth(), 9920); // 50 наковальня(1раз) и 30 с руки (1 стаков остроты)
        assertEquals(game.getBoss().getWeaknessStacks(), 2);
    }

    @Test
    void testHotaru10Round() {
        Game game = new Game();

        Hero hotaru = new HotaruHaganezuka();

        game.addToParty(hotaru);

        game.createBoss(10000, 0);
        game.tackeGameResult(10);

        assertEquals(game.getBoss().getHealth(), 9400); // 50 наковальня(1раз) и 550 с руки (10 стаков остроты)
        assertEquals(game.getBoss().getWeaknessStacks(), 10);
    }

    @Test
    void testAllHeroLoseRounds() {
        Game game = new Game();

        Hero arch = new Archer();
        Hero bloodDrinker = new BloodDrinker();
        Hero assassin = new Assassin();
        Hero support = new Support();
        Hero poisoner = new Poisoner();
        Hero hotaru = new HotaruHaganezuka();
        Hero sigma = new SigmaBoy();
        Hero spearman = new Spearman();

        game.addToParty(arch, bloodDrinker, assassin, support, sigma, spearman, poisoner, hotaru);

        game.createBoss(500000, 0);
        game.tackeGameResult(50);

        assertEquals(game.getBattleResult(), BattleResult.LOSE_ROUNDS);
    }

    @Test
    void testAllHeroLoseDefeat() {
        Game game = new Game();

        Hero arch = new Archer();
        Hero bloodDrinker = new BloodDrinker();
        Hero assassin = new Assassin();
        Hero support = new Support();
        Hero poisoner = new Poisoner();
        Hero hotaru = new HotaruHaganezuka();
        Hero sigma = new SigmaBoy();
        Hero spearman = new Spearman();

        game.addToParty(arch, bloodDrinker, assassin, support, sigma, spearman, poisoner, hotaru);

        game.createBoss(500000, 500);
        game.tackeGameResult(50);

        assertEquals(game.getBattleResult(), BattleResult.LOSE_DEFEAT);
    }

    @Test
    void testSigma() {
        Game game = new Game();

        Hero support = new Support();
        Hero support2 = new Support();
        Hero support3 = new Support();
        Hero support4 = new Support();
        Hero support5 = new Support();
        Hero sigma = new SigmaBoy();


        game.addToParty(sigma, support, support2, support3, support4, support5);

        game.createBoss(1000, 0);
        game.tackeGameResult(2);

        assertEquals(game.getBoss().getHealth(), 865); // каждый раунд + 50 хп т.е 25дмг дефолт 60хп за 2 раунда 135дмг
    }

}
