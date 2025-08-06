package com.example.skeletonsgame.game;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

public class GameView extends SurfaceView implements SurfaceHolder.Callback {
    private GameEngine gameEngine;
    private GameThread gameThread;
    private Paint paint;
    private boolean surfaceCreated = false;

    public GameView(Context context) {
        super(context);
        init(context);
    }

    public GameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public GameView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        getHolder().addCallback(this);
        setFocusable(true);

        paint = new Paint();
        paint.setAntiAlias(true);

        gameEngine = new GameEngine(context, this);
        gameThread = new GameThread();
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        surfaceCreated = true;
        if (gameThread != null && !gameThread.isRunning()) {
            gameThread = new GameThread();
            gameThread.start();
        }
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        gameEngine.setScreenSize(width, height);
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {
        surfaceCreated = false;
        if (gameThread != null) {
            gameThread.setRunning(false);
            boolean retry = true;
            while (retry) {
                try {
                    gameThread.join();
                    retry = false;
                } catch (InterruptedException e) {
                    // Spróbuj ponownie
                }
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (gameEngine != null) {
            gameEngine.handleTouch(event);
        }
        return true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (gameEngine != null) {
            gameEngine.draw(canvas, paint);
        }
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

    public void pause() {
        if (gameEngine != null) {
            gameEngine.pause();
        }
    }

    public void resume() {
        if (gameEngine != null) {
            gameEngine.resume();
        }
    }

    public void cleanup() {
        if (gameThread != null) {
            gameThread.setRunning(false);
        }
        if (gameEngine != null) {
            gameEngine.cleanup();
        }
    }

    private class GameThread extends Thread {
        private boolean running = false;
        private final int FPS = 60;
        private final long frameTime = 1000 / FPS;

        public void setRunning(boolean running) {
            this.running = running;
        }

        public boolean isRunning() {
            return running;
        }

        @Override
        public void run() {
            running = true;
            long lastTime = System.currentTimeMillis();

            while (running && surfaceCreated) {
                long currentTime = System.currentTimeMillis();
                long deltaTime = currentTime - lastTime;

                if (deltaTime >= frameTime) {
                    Canvas canvas = null;
                    try {
                        canvas = getHolder().lockCanvas();
                        if (canvas != null) {
                            // Wyczyść ekran
                            canvas.drawColor(Color.BLACK);

                            // Aktualizuj i rysuj grę
                            if (gameEngine != null) {
                                gameEngine.update(deltaTime);
                                gameEngine.draw(canvas, paint);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    } finally {
                        if (canvas != null) {
                            getHolder().unlockCanvasAndPost(canvas);
                        }
                    }
                    lastTime = currentTime;
                }

                // Krótka pauza aby nie obciążać CPU
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    running = false;
                }
            }
        }
    }
}