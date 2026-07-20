package com.herb.memorygame.input;

import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class InputHandler {
    private double lastMouseX;
    private double lastMouseY;
    private boolean mouseClicked;
    private MouseButton clickedButton;

    public void mouseClicked(MouseEvent e) {
        mouseClicked = true;
        clickedButton = e.getButton();
        lastMouseX = e.getX();
        lastMouseY = e.getY();
    }

    public void resetClick() {
        mouseClicked = false;
    }

    public double getLastMouseX() { return lastMouseX; }
    public double getLastMouseY() { return lastMouseY; }
    public boolean isMouseClicked() { return mouseClicked; }
    public MouseButton getClickedButton() { return clickedButton; }
}
