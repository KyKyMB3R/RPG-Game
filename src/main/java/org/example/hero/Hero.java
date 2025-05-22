package org.example.hero;

public abstract class Hero {
    protected int health;
    protected final int maxHealth;
    protected boolean isAlive = true;
    protected String name;
    protected int bonusDamage = 0;

    public Hero(int health, String name) {
        this.health = health;
        this.maxHealth = health;
        this.name = name;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            isAlive = false;
            health = 0;
        }
    }

    public boolean isAlive() {
        return isAlive;
    }

    public int getHealth() {
        return health;
    }

    public void heal(int hp) {
        if (isAlive) health += hp;
    }

    public String getName() {
        return name;
    }
    public int getBonusDamage() {
        return bonusDamage;
    }

    public void setBonusDamage(int bonusDamage) {
        this.bonusDamage = bonusDamage;
    }
    public void addBonusDamage(int bonusDamage) {
        this.bonusDamage += bonusDamage;
    }

    public void clearBonusDamage() {
        this.bonusDamage = 0;
    }
}
