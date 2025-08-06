package com.example.skeletonsgame.models;

public class Skeleton {
    // Parametry szkieletów
    private int HP;
    private int maxHP;
    private int damage;
    private int moveSpeed;
    private float x, y, targetX, targetY; // target to współrzędne gracza
    private boolean active;
    private long lastAttackTime;
    private int attackCooldown = 1000; // milliseconds

    // Konstruktor
    public Skeleton(float startX, float startY, int hp, int damage, int moveSpeed) {
        this.x = startX;
        this.y = startY;
        this.HP = hp;
        this.maxHP = hp;
        this.damage = damage;
        this.moveSpeed = moveSpeed;
        this.active = true;
        this.lastAttackTime = 0;
    }

    public Skeleton() {
        this(0, 0, 50, 15, 2);
    }

    // Metody gry
    public void moveTowards(float targetX, float targetY) {
        this.targetX = targetX;
        this.targetY = targetY;

        float dx = targetX - x;
        float dy = targetY - y;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if (distance > 0) {
            // Normalizuj wektor kierunku i pomnóż przez prędkość
            float moveX = (dx / distance) * moveSpeed;
            float moveY = (dy / distance) * moveSpeed;

            x += moveX;
            y += moveY;
        }
    }

    public boolean canAttack() {
        return System.currentTimeMillis() - lastAttackTime >= attackCooldown;
    }

    public void attack() {
        lastAttackTime = System.currentTimeMillis();
    }

    public void takeDamage(int damage) {
        HP -= damage;
        if (HP <= 0) {
            HP = 0;
            active = false;
        }
    }

    public float getDistanceTo(float otherX, float otherY) {
        float dx = otherX - x;
        float dy = otherY - y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    public boolean isInAttackRange(float playerX, float playerY, float attackRange) {
        return getDistanceTo(playerX, playerY) <= attackRange;
    }

    // Gettery i settery
    public boolean getActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public int getMaxHP() {
        return maxHP;
    }

    public void setMaxHP(int maxHP) {
        this.maxHP = maxHP;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getMoveSpeed() {
        return moveSpeed;
    }

    public void setMoveSpeed(int moveSpeed) {
        this.moveSpeed = moveSpeed;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getTargetX() {
        return targetX;
    }

    public void setTargetX(float targetX) {
        this.targetX = targetX;
    }

    public float getTargetY() {
        return targetY;
    }

    public void setTargetY(float targetY) {
        this.targetY = targetY;
    }

    public long getLastAttackTime() {
        return lastAttackTime;
    }

    public void setLastAttackTime(long lastAttackTime) {
        this.lastAttackTime = lastAttackTime;
    }

    public int getAttackCooldown() {
        return attackCooldown;
    }

    public void setAttackCooldown(int attackCooldown) {
        this.attackCooldown = attackCooldown;
    }
}