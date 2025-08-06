package com.example.skeletonsgame.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.skeletonsgame.R;
import com.example.skeletonsgame.models.DifficultyLevel;


public class MenuActivity extends AppCompatActivity {
    private Button easyButton, hardButton, veryHardButton, insaneButton;
    private TextView welcomeText;
    private String playerNick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        playerNick = getIntent().getStringExtra("playerNick");
        initViews();
        setupClickListeners();

        // Powitanie gracza
        if (welcomeText != null && playerNick != null) {
            welcomeText.setText("Witaj, " + playerNick + "!");
        }
    }

    private void initViews() {
        easyButton = findViewById(R.id.buttonEasy);        // Zmienione z R.id.easyButton
        hardButton = findViewById(R.id.buttonHard);        // Zmienione z R.id.hardButton
        veryHardButton = findViewById(R.id.buttonVeryHard); // Zmienione z R.id.veryHardButton
        insaneButton = findViewById(R.id.buttonInsane);     // Zmienione z R.id.insaneButton
        welcomeText = findViewById(R.id.welcomeText);       // To jest poprawne
    }

    private void setupClickListeners() {

        easyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(DifficultyLevel.EASY);
            }
        });

        hardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(DifficultyLevel.HARD);
            }
        });

        veryHardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(DifficultyLevel.VERY_HARD);
            }
        });

        insaneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(DifficultyLevel.INSANE);
            }
        });
    }

    private void startGame(DifficultyLevel difficulty) {
        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra("difficulty", difficulty);
        intent.putExtra("playerNick", playerNick);
        startActivity(intent);
    }
}