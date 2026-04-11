package com.warriortraining.mobile.input;

import android.view.MotionEvent;
import com.warriortraining.mobile.game.Vector2;

public final class TouchController {

    private static final float JOYSTICK_RADIUS = 130f;

    private final Vector2 movement = new Vector2();
    private float joystickCenterX;
    private float joystickCenterY;
    private int joystickPointerId = -1;
    private int actionPointerId = -1;
    private float actionX;
    private float actionY;

    public void setLayout(float width, float height) {
        joystickCenterX = width * 0.18f;
        joystickCenterY = height * 0.78f;
    }

    public boolean onTouchEvent(MotionEvent event) {
        int actionMasked = event.getActionMasked();
        int actionIndex = event.getActionIndex();

        if (actionMasked == MotionEvent.ACTION_DOWN || actionMasked == MotionEvent.ACTION_POINTER_DOWN) {
            int pointerId = event.getPointerId(actionIndex);
            float x = event.getX(actionIndex);
            float y = event.getY(actionIndex);

            if (distanceSquared(x, y, joystickCenterX, joystickCenterY) <= JOYSTICK_RADIUS * JOYSTICK_RADIUS && joystickPointerId == -1) {
                joystickPointerId = pointerId;
                updateMovement(x, y);
            } else if (actionPointerId == -1) {
                actionPointerId = pointerId;
                actionX = x;
                actionY = y;
            }
            return true;
        }

        if (actionMasked == MotionEvent.ACTION_MOVE) {
            for (int i = 0; i < event.getPointerCount(); i++) {
                int pointerId = event.getPointerId(i);
                if (pointerId == joystickPointerId) {
                    updateMovement(event.getX(i), event.getY(i));
                }
                if (pointerId == actionPointerId) {
                    actionX = event.getX(i);
                    actionY = event.getY(i);
                }
            }
            return true;
        }

        if (actionMasked == MotionEvent.ACTION_UP || actionMasked == MotionEvent.ACTION_POINTER_UP || actionMasked == MotionEvent.ACTION_CANCEL) {
            int pointerId = event.getPointerId(actionIndex);
            if (pointerId == joystickPointerId) {
                joystickPointerId = -1;
                movement.set(0f, 0f);
            }
            if (pointerId == actionPointerId) {
                actionPointerId = -1;
            }
            return true;
        }

        return false;
    }

    public Vector2 movement() {
        return movement;
    }

    public boolean hasActionTouch() {
        return actionPointerId != -1;
    }

    public float actionX() {
        return actionX;
    }

    public float actionY() {
        return actionY;
    }

    private void updateMovement(float x, float y) {
        float dx = x - joystickCenterX;
        float dy = y - joystickCenterY;
        float length = (float) Math.hypot(dx, dy);
        if (length < 0.0001f) {
            movement.set(0f, 0f);
            return;
        }
        float normalizedX = dx / length;
        float normalizedY = dy / length;
        float magnitude = Math.min(1f, length / JOYSTICK_RADIUS);
        movement.set(normalizedX * magnitude, normalizedY * magnitude);
    }

    private float distanceSquared(float x1, float y1, float x2, float y2) {
        float dx = x1 - x2;
        float dy = y1 - y2;
        return dx * dx + dy * dy;
    }
}