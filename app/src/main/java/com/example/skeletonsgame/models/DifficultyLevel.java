package com.example.skeletonsgame.models;

import java.io.Serializable;

public enum DifficultyLevel implements Serializable {
    EASY(1, "Łatwy", 1, 50, 10, 1),
    HARD(2, "Trudny", 2, 75, 15, 2),
    VERY_HARD(3, "Bardzo trudny", 3, 100, 20, 3),
    INSANE(4, "Szalony", 5, 150, 30, 4);

    private final int level;
    private final String displayName;
    private final int enemySpawnRate; // Enemies per second
    private final int enemyHP;
    private final int enemyDamage;
    private final int enemySpeed;

    DifficultyLevel(int level, String displayName, int enemySpawnRate,
                    int enemyHP, int enemyDamage, int enemySpeed) {
        this.level = level;
        this.displayName = displayName;
        this.enemySpawnRate = enemySpawnRate;
        this.enemyHP = enemyHP;
        this.enemyDamage = enemyDamage;
        this.enemySpeed = enemySpeed;
    }

    public int getLevel() {
        return level;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getEnemySpawnRate() {
        return enemySpawnRate;
    }

    public int getEnemyHP() {
        return enemyHP;
    }

    public int getEnemyDamage() {
        return enemyDamage;
    }

    public int getEnemySpeed() {
        return enemySpeed;
    }

    public long getSpawnInterval() {
        return 1000 / enemySpawnRate; // milliseconds between spawns
    }

    @Override
    public String toString() {
        return displayName;
    }
}