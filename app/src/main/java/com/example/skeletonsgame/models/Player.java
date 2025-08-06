package com.example.skeletonsgame.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "players")
public class Player {
    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "player_name")
    private String playerName;

    // Dane użytkownika
    @ColumnInfo(name = "player_surname")
    private String playerSurname;

    @ColumnInfo(name = "player_age")
    private int playerAge;

    @ColumnInfo(name = "player_gender")
    private String playerGender;

    @ColumnInfo(name = "player_password")
    private String playerPassword;

    @ColumnInfo(name = "player_score")
    private String playerScore;

    // Parametry postaci w grze
    @ColumnInfo(name = "attack_speed")
    private int atackSpeed;

    @ColumnInfo(name = "move_speed")
    private int moveSpeed;

    @ColumnInfo(name = "damage")
    private int damage;

    @ColumnInfo(name = "current_hp")
    private int currentHP;

    @ColumnInfo(name = "max_hp")
    private int MaxHP;

    // Parametry ruchu i strzelania (nie przechowywane w bazie)
    private transient long lastShotTime;
    private transient float x, y, rotation;
    private transient boolean isAlive = true;

    // Konstruktory
    public Player() {
        this.isAlive = true;
        this.MaxHP = 100;
        this.currentHP = 100;
        this.damage = 25;
        this.moveSpeed = 5;
        this.atackSpeed = 500;
    }

    public Player(String name, String surname, int age, String gender, String password, String score,
                  int atackSpeed, int moveSpeed, int damage) {
        this();
        this.playerName = name;
        this.playerSurname = surname;
        this.playerAge = age;
        this.playerGender = gender;
        this.playerPassword = password;
        this.playerScore = score;
        this.atackSpeed = atackSpeed;
        this.moveSpeed = moveSpeed;
        this.damage = damage;
    }

    // Metody gry
    public boolean canShoot() {
        return System.currentTimeMillis() - lastShotTime >= atackSpeed;
    }

    public void shoot() {
        lastShotTime = System.currentTimeMillis();
    }

    public void takeDamage(int damage) {
        currentHP -= damage;
        if (currentHP <= 0) {
            currentHP = 0;
            isAlive = false;
        }
    }

    public void heal(int amount) {
        currentHP += amount;
        if (currentHP > MaxHP) {
            currentHP = MaxHP;
        }
    }

    public void resetPosition(float startX, float startY) {
        this.x = startX;
        this.y = startY;
        this.rotation = 0;
    }

    // Gettery i settery
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerSurname() {
        return playerSurname;
    }

    public void setPlayerSurname(String playerSurname) {
        this.playerSurname = playerSurname;
    }

    public int getPlayerAge() {
        return playerAge;
    }

    public void setPlayerAge(int playerAge) {
        this.playerAge = playerAge;
    }

    public String getPlayerGender() {
        return playerGender;
    }

    public void setPlayerGender(String playerGender) {
        this.playerGender = playerGender;
    }

    public String getPlayerPassword() {
        return playerPassword;
    }

    public void setPlayerPassword(String playerPassword) {
        this.playerPassword = playerPassword;
    }

    public String getPlayerScore() {
        return playerScore;
    }

    public void setPlayerScore(String playerScore) {
        this.playerScore = playerScore;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public long getLastShotTime() {
        return lastShotTime;
    }

    public void setLastShotTime(long lastShotTime) {
        this.lastShotTime = lastShotTime;
    }

    public int getAtackSpeed() {
        return atackSpeed;
    }

    public void setAtackSpeed(int atackSpeed) {
        this.atackSpeed = atackSpeed;
    }

    public int getMaxHP() {
        return MaxHP;
    }

    public void setMaxHP(int maxHP) {
        MaxHP = maxHP;
    }

    public int getCurrentHP() {
        return currentHP;
    }

    public void setCurrentHP(int currentHP) {
        this.currentHP = currentHP;
    }

    public int getMoveSpeed() {
        return moveSpeed;
    }

    public void setMoveSpeed(int moveSpeed) {
        this.moveSpeed = moveSpeed;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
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

    public float getRotation() {
        return rotation;
    }

    public void setRotation(float rotation) {
        this.rotation = rotation;
    }
}