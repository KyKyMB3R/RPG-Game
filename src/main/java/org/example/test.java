package org.example;

public class test {
    public static void main(String[] args) {
        int damage = 10;
        int totalDamage = 0;
        for (int i = 0; i != 10; i++) {
            totalDamage += damage+(i*10);
            System.out.println(totalDamage);
        }
    }
}
