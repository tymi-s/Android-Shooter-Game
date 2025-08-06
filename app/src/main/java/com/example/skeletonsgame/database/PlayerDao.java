package com.example.skeletonsgame.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.skeletonsgame.models.Player;
import java.util.List;

@Dao
public interface PlayerDao {

    @Query("SELECT * FROM players")
    List<Player> getAllPlayers();

    @Query("SELECT * FROM players WHERE player_name = :name LIMIT 1")
    Player getPlayerByName(String name);

    @Query("SELECT * FROM players WHERE id = :id LIMIT 1")
    Player getPlayerById(int id);

    @Insert
    long insertPlayer(Player player);

    @Update
    void updatePlayer(Player player);

    @Delete
    void deletePlayer(Player player);

    @Query("DELETE FROM players")
    void deleteAllPlayers();

    @Query("SELECT COUNT(*) FROM players")
    int getPlayerCount();

    @Query("SELECT * FROM players ORDER BY player_score DESC LIMIT :limit")
    List<Player> getTopPlayers(int limit);
}