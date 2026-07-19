package com.herb.memorygame.view;

import com.herb.memorygame.model.GameModel;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GameView {
    private Canvas canvas;

    public GameView(Canvas canvas) {
        this.canvas = canvas;
    }

    public void render(GameModel model) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        double cellSize = model.getCellSize();
        double offsetX = (canvas.getWidth() - model.getCols() * cellSize) / 2;
        double offsetY = (canvas.getHeight() - model.getRows() * cellSize) / 2;

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);

        for (int row = 0; row < model.getRows(); row++) {
            for (int col = 0; col < model.getCols(); col++) {
                double x = offsetX + col * cellSize;
                double y = offsetY + row * cellSize;
                gc.strokeRect(x, y, cellSize, cellSize);
                gc.setFill(Color.WHITE);
                gc.fillText("?", x + cellSize/2 - 8, y + cellSize/2 + 8);
            }
        }
    }
}
