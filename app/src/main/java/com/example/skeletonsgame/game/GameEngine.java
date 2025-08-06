package com.example.skeletonsgame.game;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;
import com.example.skeletonsgame.R;
import com.example.skeletonsgame.models.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class GameEngine {
    private Context context;
    private GameView gameView;
    private Player player;
    private List<Skeleton> skeletons;
    private List<Bullet> bullets;
    private DifficultyLevel difficulty;
    private String playerNick;

    // DODANE: Bitmapy dla tekstur
    private Bitmap playerBitmap;
    private Bitmap skeletonBitmap;

    // Parametry ekranu
    private int screenWidth;
    private int screenHeight;

    // Stan gry
    private boolean gameRunning;
    private boolean gamePaused;
    private long lastSkeletonSpawn;
    private int score;
    private Random random;

    // Parametry kontroli
    private InputHandler inputHandler;

    // Kontrola ruchu gracza
    private boolean playerMovingUp = false;
    private boolean playerMovingDown = false;
    private boolean playerMovingLeft = false;
    private boolean playerMovingRight = false;

    public GameEngine(Context context, GameView gameView) {
        this.context = context;
        this.gameView = gameView;
        this.skeletons = new ArrayList<>();
        this.bullets = new ArrayList<>();
        this.random = new Random();
        this.inputHandler = new InputHandler();

        // DODANE: Załaduj tekstury
        loadTextures();

        initializePlayer();
    }

    // DODANA METODA: Ładowanie tekstur
    private void loadTextures() {
        try {
            // Załaduj oryginalną teksturę gracza
            Bitmap originalPlayerBitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.player_character);
            // Przeskaluj do odpowiedniego rozmiaru (50x50 pikseli)
            playerBitmap = Bitmap.createScaledBitmap(originalPlayerBitmap, 80, 80, false);

            // Załaduj oryginalną teksturę szkieleta
            Bitmap originalSkeletonBitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.skeleton_enemy);
            // Przeskaluj do odpowiedniego rozmiaru (40x40 pikseli)
            skeletonBitmap = Bitmap.createScaledBitmap(originalSkeletonBitmap, 80, 80, false);
        } catch (Exception e) {
            e.printStackTrace();
            // Jeśli nie uda się załadować tekstur, ustaw null - wtedy będą rysowane kolorowe kółka
            playerBitmap = null;
            skeletonBitmap = null;
        }
    }

    private void initializePlayer() {
        player = new Player();
        player.setPlayerName("Player");
        player.setMaxHP(100);
        player.setCurrentHP(100);
        player.setDamage(25);
        player.setMoveSpeed(8);
        player.setAtackSpeed(300); // 300ms między strzałami
        player.setAlive(true);
    }

    public void setScreenSize(int width, int height) {
        this.screenWidth = width;
        this.screenHeight = height;

        // Umieść gracza na środku ekranu
        if (player != null) {
            player.setX(width / 2f);
            player.setY(height / 2f);
        }
    }

    public void setDifficulty(DifficultyLevel difficulty) {
        this.difficulty = difficulty;
    }

    public void setPlayerNick(String playerNick) {
        this.playerNick = playerNick;
        if (player != null) {
            player.setPlayerName(playerNick);
        }
    }

    public void setPlayerMovement(boolean up, boolean down, boolean left, boolean right) {
        this.playerMovingUp = up;
        this.playerMovingDown = down;
        this.playerMovingLeft = left;
        this.playerMovingRight = right;
    }

    public void startGame() {
        gameRunning = true;
        gamePaused = false;
        score = 0;
        lastSkeletonSpawn = System.currentTimeMillis();

        // Wyczyść listy
        skeletons.clear();
        bullets.clear();

        // Zresetuj gracza
        if (player != null) {
            player.setCurrentHP(player.getMaxHP());
            player.setAlive(true);
            player.resetPosition(screenWidth / 2f, screenHeight / 2f);
        }
    }

    public void update(long deltaTime) {
        if (!gameRunning || gamePaused || player == null || !player.isAlive()) {
            return;
        }

        // Aktualizuj input
        inputHandler.update();

        // Aktualizuj pozycję gracza na podstawie przycisków
        updatePlayerPosition();

        // Spawn szkieletów
        spawnSkeletons();

        // Aktualizuj pociski
        updateBullets();

        // Aktualizuj szkielety
        updateSkeletons();

        // Sprawdź kolizje
        checkCollisions();

        // Usuń nieaktywne obiekty
        cleanupObjects();
    }

    private void updatePlayerPosition() {
        if (player == null || !player.isAlive()) return;

        float playerSpeed = player.getMoveSpeed();
        float currentX = player.getX();
        float currentY = player.getY();

        // Oblicz nową pozycję
        if (playerMovingUp) {
            currentY -= playerSpeed;
        }
        if (playerMovingDown) {
            currentY += playerSpeed;
        }
        if (playerMovingLeft) {
            currentX -= playerSpeed;
        }
        if (playerMovingRight) {
            currentX += playerSpeed;
        }

        // Ograniczenia ekranu (z marginesem dla rozmiaru gracza)
        float playerRadius = 25f;
        currentX = Math.max(playerRadius, Math.min(screenWidth - playerRadius, currentX));
        currentY = Math.max(playerRadius, Math.min(screenHeight - playerRadius, currentY));

        // Ustaw nową pozycję
        player.setX(currentX);
        player.setY(currentY);
    }

    private void spawnSkeletons() {
        if (difficulty == null) return;

        long currentTime = System.currentTimeMillis();
        if (currentTime - lastSkeletonSpawn >= difficulty.getSpawnInterval()) {
            spawnSkeleton();
            lastSkeletonSpawn = currentTime;
        }
    }

    private void spawnSkeleton() {
        float x, y;

        // Spawn na krawędzi ekranu
        int side = random.nextInt(4);
        switch (side) {
            case 0: // Góra
                x = random.nextFloat() * screenWidth;
                y = 0;
                break;
            case 1: // Prawo
                x = screenWidth;
                y = random.nextFloat() * screenHeight;
                break;
            case 2: // Dół
                x = random.nextFloat() * screenWidth;
                y = screenHeight;
                break;
            default: // Lewo
                x = 0;
                y = random.nextFloat() * screenHeight;
                break;
        }

        Skeleton skeleton = new Skeleton(x, y,
                difficulty.getEnemyHP(),
                difficulty.getEnemyDamage(),
                difficulty.getEnemySpeed());
        skeletons.add(skeleton);
    }

    private void updateBullets() {
        for (Bullet bullet : bullets) {
            if (bullet.isActive()) {
                bullet.positionUpdate();

                // Sprawdź czy pocisk jest poza ekranem
                if (bullet.isOutOfBounds(screenWidth, screenHeight)) {
                    bullet.deactivate();
                }
            }
        }
    }

    private void updateSkeletons() {
        for (Skeleton skeleton : skeletons) {
            if (skeleton.getActive() && player != null) {
                // Porusz szkielet w kierunku gracza
                skeleton.moveTowards(player.getX(), player.getY());

                // Sprawdź czy może zaatakować gracza
                if (skeleton.isInAttackRange(player.getX(), player.getY(), 50f) &&
                        skeleton.canAttack()) {
                    skeleton.attack();
                    player.takeDamage(skeleton.getDamage());
                }
            }
        }
    }

    private void checkCollisions() {
        // Kolizje pocisk-szkielet
        for (Bullet bullet : bullets) {
            if (!bullet.isActive()) continue;

            for (Skeleton skeleton : skeletons) {
                if (!skeleton.getActive()) continue;

                if (bullet.intersectsCircle(skeleton.getX(), skeleton.getY(), 30f)) {
                    skeleton.takeDamage(bullet.getDamage());
                    bullet.deactivate();

                    if (!skeleton.getActive()) {
                        score += 10 * difficulty.getLevel();
                    }
                    break;
                }
            }
        }
    }

    private void cleanupObjects() {
        // Usuń nieaktywne pociski
        bullets.removeIf(bullet -> !bullet.isActive());

        // Usuń nieaktywne szkielety
        skeletons.removeIf(skeleton -> !skeleton.getActive());
    }

    public void handleTouch(MotionEvent event) {
        if (!gameRunning || gamePaused || player == null || !player.isAlive()) {
            return;
        }

        inputHandler.handleTouch(event);
    }

    // ZMODYFIKOWANA METODA: Rysowanie z teksturami
    public void draw(Canvas canvas, Paint paint) {
        if (canvas == null || paint == null) return;

        // Rysuj gracza
        if (player != null && player.isAlive()) {
            if (playerBitmap != null) {
                // Rysuj teksturę gracza (wyśrodkowaną na pozycji gracza)
                float left = player.getX() - playerBitmap.getWidth() / 2f;
                float top = player.getY() - playerBitmap.getHeight() / 2f;
                canvas.drawBitmap(playerBitmap, left, top, paint);
            } else {
                // Fallback - rysuj zielone kółko jeśli tekstura się nie załadowała
                paint.setColor(Color.GREEN);
                canvas.drawCircle(player.getX(), player.getY(), 25, paint);
            }
        }

        // Rysuj szkielety
        for (Skeleton skeleton : skeletons) {
            if (skeleton.getActive()) {
                if (skeletonBitmap != null) {
                    // Rysuj teksturę szkieleta (wyśrodkowaną na pozycji szkieleta)
                    float left = skeleton.getX() - skeletonBitmap.getWidth() / 2f;
                    float top = skeleton.getY() - skeletonBitmap.getHeight() / 2f;
                    canvas.drawBitmap(skeletonBitmap, left, top, paint);
                } else {
                    // Fallback - rysuj czerwone kółko jeśli tekstura się nie załadowała
                    paint.setColor(Color.RED);
                    canvas.drawCircle(skeleton.getX(), skeleton.getY(), 20, paint);
                }
            }
        }

        // Rysuj pociski (pozostają jako żółte kółka)
        paint.setColor(Color.YELLOW);
        for (Bullet bullet : bullets) {
            if (bullet.isActive()) {
                canvas.drawCircle(bullet.getX(), bullet.getY(), 5, paint);
            }
        }

        // Rysuj UI
        drawUI(canvas, paint);
    }

    private void drawUI(Canvas canvas, Paint paint) {
        paint.setColor(Color.WHITE);
        paint.setTextSize(40);

        // HP gracza
        if (player != null) {
            canvas.drawText("HP: " + player.getCurrentHP() + "/" + player.getMaxHP(), 20, 50, paint);
        }

        // Wynik
        canvas.drawText("Score: " + score, 20, 100, paint);

        // Poziom trudności
        if (difficulty != null) {
            canvas.drawText("Difficulty: " + difficulty.getDisplayName(), 20, 150, paint);
        }

        // Game Over
        if (player != null && !player.isAlive()) {
            paint.setTextSize(60);
            paint.setColor(Color.RED);
            canvas.drawText("GAME OVER", screenWidth/2 - 150, screenHeight/2, paint);
            paint.setTextSize(40);
            canvas.drawText("Final Score: " + score, screenWidth/2 - 120, screenHeight/2 + 60, paint);
        }

        // Informacja o pauzowaniu
        if (gamePaused) {
            paint.setTextSize(60);
            paint.setColor(Color.YELLOW);
            canvas.drawText("PAUSED", screenWidth/2 - 100, screenHeight/2, paint);
        }
    }

    public void pause() {
        gamePaused = true;
    }

    public void resume() {
        gamePaused = false;
    }

    public void pauseGame() {
        gamePaused = !gamePaused;
    }

    // ZMODYFIKOWANA METODA: Dodane zwolnienie bitmap
    public void cleanup() {
        gameRunning = false;
        if (skeletons != null) skeletons.clear();
        if (bullets != null) bullets.clear();

        // Zwolnij zasoby bitmap
        if (playerBitmap != null && !playerBitmap.isRecycled()) {
            playerBitmap.recycle();
            playerBitmap = null;
        }
        if (skeletonBitmap != null && !skeletonBitmap.isRecycled()) {
            skeletonBitmap.recycle();
            skeletonBitmap = null;
        }
    }

    private class InputHandler {
        private float lastTouchX, lastTouchY;
        private boolean shooting = false;

        public void handleTouch(MotionEvent event) {
            float x = event.getX();
            float y = event.getY();

            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                case MotionEvent.ACTION_MOVE:
                    lastTouchX = x;
                    lastTouchY = y;
                    shooting = true;
                    shoot(x, y);
                    break;
                case MotionEvent.ACTION_UP:
                    shooting = false;
                    break;
            }
        }

        private void shoot(float targetX, float targetY) {
            if (player == null || !player.isAlive() || !player.canShoot()) {
                return;
            }

            Bullet bullet = new Bullet(
                    player.getX(),
                    player.getY(),
                    targetX,
                    targetY,
                    player.getDamage(),
                    15f
            );
            bullets.add(bullet);
            player.shoot();
        }

        public void update() {
            // Kontynuuj strzelanie jeśli gracz trzyma palec na ekranie
            if (shooting && player != null && player.canShoot()) {
                shoot(lastTouchX, lastTouchY);
            }
        }
    }
}