package com.herb.memorygame.controller;

import com.herb.memorygame.input.InputHandler;
import com.herb.memorygame.model.Card;
import com.herb.memorygame.model.GameModel;
import com.herb.memorygame.view.GameView;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.input.MouseButton;

public class GameController {
    private GameModel model;
    private GameView view;
    private InputHandler input;
    private AnimationTimer gameLoop;
    private boolean processingClick = false;

    public GameController(GameModel model, GameView view, Scene scene) {
        this.model = model;
        this.view = view;
        this.input = new InputHandler();
        attachInputHandlers(scene);
    }

    private void attachInputHandlers(Scene scene) {
        scene.setOnMouseClicked(e -> input.mouseClicked(e));
    }

    public void start() {
        gameLoop = new AnimationTimer() {
            long lastUpdate = 0;
            @Override
            public void handle(long now) {
                if (lastUpdate == 0) {
                    lastUpdate = now;
                    return;
                }
                double deltaTime = (now - lastUpdate) / 1_000_000_000.0;
                update(deltaTime);
                view.render(model);
                lastUpdate = now;
            }
        };
        gameLoop.start();
    }

    private void update(double deltaTime) {
        if (input.isMouseClicked() && input.getClickedButton() == MouseButton.PRIMARY && !processingClick) {
            processingClick = true;
            double mouseX = input.getLastMouseX();
            double mouseY = input.getLastMouseY();

            double cellSize = model.getCellSize();
            double offsetX = (view.getCanvasWidth() - model.getCols() * cellSize) / 2;
            double offsetY = (view.getCanvasHeight() - model.getRows() * cellSize) / 2;

            int col = (int) ((mouseX - offsetX) / cellSize);
            int row = (int) ((mouseY - offsetY) / cellSize);

            if (row >= 0 && row < model.getRows() && col >= 0 && col < model.getCols()) {
                Card card = model.getCard(row, col);
                System.out.println("Clicked: row=" + row + ", col=" + col + ", value=" + card.getValue());
                card.flip();
            }

            input.resetClick();
            processingClick = false;
        }
    }
}
