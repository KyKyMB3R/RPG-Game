package org.example.hero;

import java.util.List;

public class Boss {
    private int health;
    private int baseDamage;
    private int poisonStacks = 0;
    private int weaknessStacks = 0;
    private int bleedingStacks = 0;
    int maxHealth;
    final static int BLEEDING_DAMAGE = 5;
    final static int WEAKNESS_DAMAGE = 5;

    public Boss(int health, int baseDamage) {
        this.health = health;
        this.baseDamage = baseDamage;
        this.maxHealth = health;
    }

    public void takeDamage(int damage, int bonusDamage) {
        health -=  bonusDamage + damage + (bleedingStacks * BLEEDING_DAMAGE);
    }

    public void attack(List<Hero> heroes) {
        int remainingDamage = baseDamage - (weaknessStacks * WEAKNESS_DAMAGE);
        if (remainingDamage <= 0) return;
        for (Hero hero : heroes) {
            if (!hero.isAlive()) continue;
            int heroHP = hero.getHealth();
            if (remainingDamage >= heroHP) {
                remainingDamage -= heroHP;
                hero.takeDamage(heroHP);
            } else {
                hero.takeDamage(remainingDamage);
                break;
            }
        }
    }

    public void takeStackDamage() {
        if (poisonStacks == 0) return;
        int damage = poisonStacks * 10;
        takeDamage(damage, 0);
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public int getBleedingStacks() {
        return bleedingStacks;
    }

    public void setBleedingStacks(int bleedingStacks) {
        this.bleedingStacks = bleedingStacks;
    }

    public void addBleedingStacks(int bleedingStacks) {
        this.bleedingStacks += bleedingStacks;
    }

    public void setBaseDamage(int baseDamage) {
        this.baseDamage = baseDamage;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getPoisonStacks() {
        return poisonStacks;
    }

    public void setPoisonStacks(int poisonStacks) {
        this.poisonStacks = poisonStacks;
    }

    public void addPoisonStack(int poisonStacks) {
        this.poisonStacks += poisonStacks;
    }

    public int getWeaknessStacks() {
        return weaknessStacks;
    }

    public void setWeaknessStacks(int weaknessStacks) {
        this.weaknessStacks = weaknessStacks;
    }

    public void addWeaknessStack(int weaknessStacks) {
        this.weaknessStacks += weaknessStacks;
    }
}