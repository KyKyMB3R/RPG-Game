package org.example;

public enum BattleResult {
    WIN("Отряд победил босса!"),
    LOSE_DEFEAT("Все герои погибли."),
    LOSE_ROUNDS("Босс не побежден за отведенное число раундов.");

    public final String description;

    BattleResult(String description) {
        this.description = description;
    }
}