package com.example.skeletonsgame.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import java.time.LocalDateTime;

@Entity(tableName = "users")
public class Login {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "nickname")
    private String nickname;

    @ColumnInfo(name = "date_of_login")
    private String date;

    // Konstruktor domyślny
    public Login() {}

    // Konstruktor z nickname
    public Login(String nickname) {
        this.nickname = nickname;
        this.date = LocalDateTime.now().toString();
    }

    // Gettery i settery
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Login{" +
                "id=" + id +
                ", nickname='" + nickname + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}