package com.herb.memorygame.controller;

import com.herb.memorygame.input.InputHandler;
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
        if (scene != null) attachInputHandlers(scene);
    }

    public void setScene(Scene scene) {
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
        model.updateTimer(deltaTime);
        model.updateFlipDelay(deltaTime);
        model.updateFlipProgress(deltaTime);

        if (input.isMouseClicked() && input.getClickedButton() == MouseButton.PRIMARY && !processingClick) {
            processingClick = true;
            double mouseX = input.getLastMouseX();
            double mouseY = input.getLastMouseY();

            if (view.isRestartButtonClicked(mouseX, mouseY)) {
                model.resetGame();
                input.resetClick();
                processingClick = false;
                return;
            }

            double cellSize = model.getCellSize();
            double offsetX = (view.getCanvasWidth() - model.getCols() * cellSize) / 2;
            double offsetY = (view.getCanvasHeight() - model.getRows() * cellSize) / 2 + 20;

            int col = (int) ((mouseX - offsetX) / cellSize);
            int row = (int) ((mouseY - offsetY) / cellSize);

            if (row >= 0 && row < model.getRows() && col >= 0 && col < model.getCols()) {
                handleCardClick(row, col);
            }

            input.resetClick();
            processingClick = false;
        }
    }

    private void handleCardClick(int row, int col) {
        boolean selected = model.selectCard(row, col);
        if (!selected) return;
        if (model.areBothSelected()) {
            model.checkMatch();
        }
    }
}
