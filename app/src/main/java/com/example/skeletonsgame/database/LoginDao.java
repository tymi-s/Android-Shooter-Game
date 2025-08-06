package com.example.skeletonsgame.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;
import com.example.skeletonsgame.models.Login;
import java.util.List;

@Dao
public interface LoginDao {

    @Insert
    long insertLogin(Login login);

    @Update
    void updateLogin(Login login);

    @Delete
    void deleteLogin(Login login);

    @Query("SELECT * FROM users")
    List<Login> getAllLogins();

    @Query("SELECT * FROM users WHERE nickname = :nickname LIMIT 1")
    Login getLoginByNickname(String nickname);

    @Query("SELECT * FROM users ORDER BY date_of_login DESC LIMIT 1")
    Login getLastLogin();

    @Query("DELETE FROM users")
    void deleteAllLogins();
}