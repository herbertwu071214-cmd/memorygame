package com.herb.memorygame.view;

import com.herb.memorygame.model.Card;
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

        for (int row = 0; row < model.getRows(); row++) {
            for (int col = 0; col < model.getCols(); col++) {
                Card card = model.getCard(row, col);
                double x = offsetX + col * cellSize;
                double y = offsetY + row * cellSize;

                if (card.isMatched()) {
                    gc.setFill(Color.rgb(50, 50, 50, 0.5));
                } else if (card.isFaceUp()) {
                    gc.setFill(Color.WHITE);
                } else {
                    gc.setFill(Color.DARKGRAY);
                }
                gc.fillRect(x, y, cellSize, cellSize);
                gc.setStroke(Color.WHITE);
                gc.strokeRect(x, y, cellSize, cellSize);

                gc.setFill(Color.BLACK);
                gc.setFont(javafx.scene.text.Font.font(30));
                if (card.isFaceUp() && !card.isMatched()) {
                    gc.fillText(card.getValue(), x + cellSize/2 - 15, y + cellSize/2 + 10);
                } else if (!card.isMatched()) {
                    gc.setFill(Color.WHITE);
                    gc.fillText("?", x + cellSize/2 - 10, y + cellSize/2 + 10);
                }
            }
        }
    }

    public double getCanvasWidth() { return canvas.getWidth(); }
    public double getCanvasHeight() { return canvas.getHeight(); }
}
