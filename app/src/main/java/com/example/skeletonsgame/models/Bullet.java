package com.example.skeletonsgame.models;

public class Bullet {
    // Parametry pocisków
    private float x, y;
    private float speedX, speedY;
    private int damage;
    private boolean isActive;
    private float speed;
    private float maxDistance;
    private float traveledDistance;

    // Konstruktor
    public Bullet(float startX, float startY, float targetX, float targetY, int damage, float speed) {
        this.x = startX;
        this.y = startY;
        this.damage = damage;
        this.speed = speed;
        this.isActive = true;
        this.maxDistance = 800f; // Maksymalny zasięg pocisku
        this.traveledDistance = 0f;

        // Oblicz kierunek ruchu
        float distance = (float) Math.sqrt(Math.pow(targetX - startX, 2) + Math.pow(targetY - startY, 2));

        if (distance > 0) {
            this.speedX = (targetX - startX) / distance * speed;
            this.speedY = (targetY - startY) / distance * speed;
        } else {
            this.speedX = 0;
            this.speedY = speed; // Domyślny kierunek w górę
        }
    }

    // Alternatywny konstruktor z kątem
    public Bullet(float startX, float startY, float angle, int damage, float speed) {
        this.x = startX;
        this.y = startY;
        this.damage = damage;
        this.speed = speed;
        this.isActive = true;
        this.maxDistance = 800f;
        this.traveledDistance = 0f;

        // Oblicz prędkość na podstawie kąta
        this.speedX = (float) (Math.cos(Math.toRadians(angle)) * speed);
        this.speedY = (float) (Math.sin(Math.toRadians(angle)) * speed);
    }

    // Metody
    public void positionUpdate() {
        if (!isActive) return;

        // Aktualizuj pozycję
        float oldX = x;
        float oldY = y;

        this.x += speedX;
        this.y += speedY;

        // Oblicz przebytą odległość
        float deltaX = x - oldX;
        float deltaY = y - oldY;
        traveledDistance += Math.sqrt(deltaX * deltaX + deltaY * deltaY);

        // Dezaktywuj pocisk jeśli przebył maksymalną odległość
        if (traveledDistance >= maxDistance) {
            isActive = false;
        }
    }

    public boolean isOutOfBounds(int screenWidth, int screenHeight) {
        return x < 0 || x > screenWidth || y < 0 || y > screenHeight;
    }

    public void deactivate() {
        isActive = false;
    }

    // Sprawdź kolizję z prostokątnym obiektem
    public boolean intersects(float objX, float objY, float objWidth, float objHeight) {
        return x >= objX && x <= objX + objWidth && y >= objY && y <= objY + objHeight;
    }

    // Sprawdź kolizję z okrągłym obiektem
    public boolean intersectsCircle(float centerX, float centerY, float radius) {
        float dx = x - centerX;
        float dy = y - centerY;
        return Math.sqrt(dx * dx + dy * dy) <= radius;
    }

    // Gettery i settery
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

    public float getSpeedX() {
        return speedX;
    }

    public void setSpeedX(float speedX) {
        this.speedX = speedX;
    }

    public float getSpeedY() {
        return speedY;
    }

    public void setSpeedY(float speedY) {
        this.speedY = speedY;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public float getMaxDistance() {
        return maxDistance;
    }

    public void setMaxDistance(float maxDistance) {
        this.maxDistance = maxDistance;
    }

    public float getTraveledDistance() {
        return traveledDistance;
    }

    public void setTraveledDistance(float traveledDistance) {
        this.traveledDistance = traveledDistance;
    }
}