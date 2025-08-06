package com.example.skeletonsgame.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.skeletonsgame.R;
import com.example.skeletonsgame.database.AppDatabase;
import com.example.skeletonsgame.models.Player;

public class LoginActivity extends AppCompatActivity {
    private EditText nicknameEditText;
    private Button loginButton;
    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        database = AppDatabase.getDatabase(this);
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        nicknameEditText = findViewById(R.id.nicknameEditText);
        loginButton = findViewById(R.id.loginButton);
    }

    private void setupClickListeners() {
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        String nickname = nicknameEditText.getText().toString().trim();

        if (nickname.isEmpty()) {
            Toast.makeText(this, "Wprowadź nick!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (nickname.length() < 3) {
            Toast.makeText(this, "Nick musi mieć minimum 3 znaki!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Zapisz gracza do bazy danych w tle
        new Thread(() -> {
            Player existingPlayer = database.playerDao().getPlayerByName(nickname);
            if (existingPlayer == null) {
                // Utwórz nowego gracza
                Player newPlayer = new Player();
                newPlayer.setPlayerName(nickname);
                newPlayer.setMaxHP(100);
                newPlayer.setCurrentHP(100);
                newPlayer.setDamage(25);
                newPlayer.setMoveSpeed(5);
                newPlayer.setAtackSpeed(500); // milliseconds between shots
                newPlayer.setAlive(true);

                database.playerDao().insertPlayer(newPlayer);
            }

            // Przejdź do menu na głównym wątku
            runOnUiThread(() -> {
                Intent intent = new Intent(LoginActivity.this, MenuActivity.class);
                intent.putExtra("playerNick", nickname);
                startActivity(intent);
                finish();
            });
        }).start();
    }
}