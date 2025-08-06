package com.example.skeletonsgame.activities;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.skeletonsgame.R;
import com.example.skeletonsgame.game.GameView;
import com.example.skeletonsgame.game.GameEngine;
import com.example.skeletonsgame.models.DifficultyLevel;

public class GameActivity extends AppCompatActivity {
    private GameView gameView;
    private GameEngine gameEngine;
    private DifficultyLevel difficulty;
    private String playerNick;

    // Przyciski kierunkowe
    private Button btnUp, btnDown, btnLeft, btnRight, btnPause;

    // Zmienne kontroli ruchu
    private boolean movingUp = false;
    private boolean movingDown = false;
    private boolean movingLeft = false;
    private boolean movingRight = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Ukryj status bar i navigation bar dla pełnego ekranu
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_game);

        // Pobierz dane z Intent
        difficulty = (DifficultyLevel) getIntent().getSerializableExtra("difficulty");
        playerNick = getIntent().getStringExtra("playerNick");

        // Znajdź GameView
        gameView = findViewById(R.id.gameView);

        // Inicjalizuj przyciski
        initializeButtons();

        // Skonfiguruj grę
        setupGame();
    }

    private void initializeButtons() {
        try {
            btnUp = findViewById(R.id.btnUp);
            btnDown = findViewById(R.id.btnDown);
            btnLeft = findViewById(R.id.btnLeft);
            btnRight = findViewById(R.id.btnRight);
            btnPause = findViewById(R.id.btnPause);

            // Sprawdź czy wszystkie przyciski zostały znalezione
            if (btnUp == null || btnDown == null || btnLeft == null ||
                    btnRight == null || btnPause == null) {
                throw new RuntimeException("Nie można znaleźć wszystkich przycisków w layout");
            }

            setupButtonListeners();
        } catch (Exception e) {
            e.printStackTrace();
            // Możesz dodać logowanie błędu lub wyświetlić Toast
        }
    }

    private void setupButtonListeners() {
        // Przycisk w górę
        btnUp.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        movingUp = true;
                        updatePlayerMovement();
                        v.performClick(); // Dodane dla accessibility
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        movingUp = false;
                        updatePlayerMovement();
                        return true;
                }
                return false;
            }
        });

        // Przycisk w dół
        btnDown.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        movingDown = true;
                        updatePlayerMovement();
                        v.performClick(); // Dodane dla accessibility
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        movingDown = false;
                        updatePlayerMovement();
                        return true;
                }
                return false;
            }
        });

        // Przycisk w lewo
        btnLeft.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        movingLeft = true;
                        updatePlayerMovement();
                        v.performClick(); // Dodane dla accessibility
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        movingLeft = false;
                        updatePlayerMovement();
                        return true;
                }
                return false;
            }
        });

        // Przycisk w prawo
        btnRight.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        movingRight = true;
                        updatePlayerMovement();
                        v.performClick(); // Dodane dla accessibility
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        movingRight = false;
                        updatePlayerMovement();
                        return true;
                }
                return false;
            }
        });

        // Przycisk pauzy
        btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (gameEngine != null) {
                    gameEngine.pauseGame();
                }
            }
        });
    }

    private void updatePlayerMovement() {
        if (gameEngine != null) {
            gameEngine.setPlayerMovement(movingUp, movingDown, movingLeft, movingRight);
        }
    }

    private void setupGame() {
        if (gameView != null) {
            gameEngine = gameView.getGameEngine();
            if (gameEngine != null) {
                gameEngine.setDifficulty(difficulty);
                gameEngine.setPlayerNick(playerNick);
                gameEngine.startGame();
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (gameView != null) {
            gameView.pause();
        }
        // Zatrzymaj ruch przy pauzowaniu
        resetMovementFlags();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (gameView != null) {
            gameView.resume();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameView != null) {
            gameView.cleanup();
        }
    }

    @Override
    public void onBackPressed() {
        if (gameEngine != null) {
            gameEngine.pauseGame();
        }
        super.onBackPressed();
    }

    private void resetMovementFlags() {
        movingUp = false;
        movingDown = false;
        movingLeft = false;
        movingRight = false;
        updatePlayerMovement();
    }
}