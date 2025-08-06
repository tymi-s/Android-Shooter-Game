package com.example.skeletonsgame.game;

import android.view.MotionEvent;

public class InputHandler {
    private float touchX, touchY;
    private boolean isTouching;
    private long lastInputTime;

    // Strefy kontrolne (opcjonalnie dla przyszłego użycia)
    private boolean moveZoneActive = false;
    private boolean shootZoneActive = false;

    public InputHandler() {
        reset();
    }

    public void handleTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                touchX = event.getX();
                touchY = event.getY();
                isTouching = true;
                lastInputTime = System.currentTimeMillis();
                break;

            case MotionEvent.ACTION_MOVE:
                if (isTouching) {
                    touchX = event.getX();
                    touchY = event.getY();
                    lastInputTime = System.currentTimeMillis();
                }
                break;

            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                isTouching = false;
                break;
        }
    }

    public void handleMultiTouch(MotionEvent event) {
        int pointerCount = event.getPointerCount();

        for (int i = 0; i < pointerCount; i++) {
            float x = event.getX(i);
            float y = event.getY(i);

            // Możesz tutaj zaimplementować różne strefy dla różnych akcji
            // Na przykład: lewa strona ekranu = ruch, prawa = strzał
        }
    }

    public boolean isTouching() {
        return isTouching;
    }

    public float getTouchX() {
        return touchX;
    }

    public float getTouchY() {
        return touchY;
    }

    public boolean isRecentTouch(long maxAge) {
        return System.currentTimeMillis() - lastInputTime <= maxAge;
    }

    public void reset() {
        touchX = 0;
        touchY = 0;
        isTouching = false;
        lastInputTime = 0;
        moveZoneActive = false;
        shootZoneActive = false;
    }

    // Metody pomocnicze dla różnych stref ekranu
    public boolean isTouchInLeftHalf(float screenWidth) {
        return touchX < screenWidth / 2;
    }

    public boolean isTouchInRightHalf(float screenWidth) {
        return touchX >= screenWidth / 2;
    }

    public boolean isTouchInTopHalf(float screenHeight) {
        return touchY < screenHeight / 2;
    }

    public boolean isTouchInBottomHalf(float screenHeight) {
        return touchY >= screenHeight / 2;
    }

    // Oblicz odległość od punktu
    public float getDistanceFrom(float x, float y) {
        float dx = touchX - x;
        float dy = touchY - y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    // Oblicz kąt w kierunku dotyku
    public float getAngleFrom(float fromX, float fromY) {
        float dx = touchX - fromX;
        float dy = touchY - fromY;
        return (float) Math.toDegrees(Math.atan2(dy, dx));
    }
}