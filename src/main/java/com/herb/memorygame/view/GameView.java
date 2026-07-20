package com.herb.memorygame.view;

import com.herb.memorygame.model.Card;
import com.herb.memorygame.model.GameModel;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.geometry.VPos;

public class GameView {
    private Canvas canvas;
    private double restartButtonX = 450;
    private double restartButtonY = 10;
    private double restartButtonWidth = 120;
    private double restartButtonHeight = 35;

    public GameView(Canvas canvas) {
        this.canvas = canvas;
    }

    public void render(GameModel model) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        
        gc.setTextAlign(TextAlignment.LEFT);
        gc.setTextBaseline(VPos.BASELINE);
        
        gc.setFill(Color.rgb(20, 20, 40));
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        gc.fillText("🧠 Memory Game", 20, 30);

        double cellSize = model.getCellSize();
        double offsetX = (canvas.getWidth() - model.getCols() * cellSize) / 2;
        double offsetY = (canvas.getHeight() - model.getRows() * cellSize) / 2 + 20;

        gc.setFill(Color.rgb(30, 30, 60));
        gc.fillRoundRect(offsetX - 10, offsetY - 10, model.getCols() * cellSize + 20, model.getRows() * cellSize + 20, 15, 15);

        for (int row = 0; row < model.getRows(); row++) {
            for (int col = 0; col < model.getCols(); col++) {
                Card card = model.getCard(row, col);
                double x = offsetX + col * cellSize + 5;
                double y = offsetY + row * cellSize + 5;
                double size = cellSize - 10;

                double cx = x + size / 2;
                double cy = y + size / 2;

                double flipProgress = card.getFlipProgress();
                double scaleX = Math.abs(1.0 - 2.0 * flipProgress);
                
                boolean isVisuallyFaceUp = (flipProgress < 0.5) ? !card.isFaceUp() : card.isFaceUp();
                if (card.isMatched()) {
                    isVisuallyFaceUp = true;
                }

                gc.save();
                gc.translate(cx, cy);
                gc.scale(scaleX, 1.0);
                gc.translate(-cx, -cy);

                gc.setFill(Color.rgb(0, 0, 0, 0.3));
                gc.fillRoundRect(x + 3, y + 3, size, size, 10, 10);

                if (card.isMatched()) {
                    gc.setFill(Color.rgb(40, 75, 50));
                    gc.fillRoundRect(x, y, size, size, 10, 10);
                    gc.setStroke(Color.rgb(80, 200, 100));
                    gc.setLineWidth(2.5);
                    gc.strokeRoundRect(x, y, size, size, 10, 10);

                    gc.save();
                    gc.setGlobalAlpha(0.4);
                    gc.setFont(Font.font("Segoe UI Emoji", FontWeight.BOLD, size * 0.55));
                    gc.setTextAlign(TextAlignment.CENTER);
                    gc.setTextBaseline(VPos.CENTER);
                    gc.setFill(Color.WHITE);
                    gc.fillText(card.getValue(), cx, cy);
                    gc.restore();

                    gc.setFill(Color.rgb(100, 255, 120));
                    gc.setFont(Font.font("Arial", FontWeight.BOLD, size * 0.45));
                    gc.setTextAlign(TextAlignment.CENTER);
                    gc.setTextBaseline(VPos.CENTER);
                    gc.fillText("✓", cx, cy);
                } else if (isVisuallyFaceUp) {
                    gc.setFill(Color.WHITE);
                    gc.fillRoundRect(x, y, size, size, 10, 10);
                    gc.setStroke(Color.rgb(100, 100, 250));
                    gc.setLineWidth(2.5);
                    gc.strokeRoundRect(x, y, size, size, 10, 10);

                    gc.setFill(Color.BLACK);
                    gc.setFont(Font.font("Segoe UI Emoji", FontWeight.BOLD, size * 0.55));
                    gc.setTextAlign(TextAlignment.CENTER);
                    gc.setTextBaseline(VPos.CENTER);
                    gc.fillText(card.getValue(), cx, cy);
                } else {
                    gc.setFill(Color.rgb(25, 25, 65));
                    gc.fillRoundRect(x, y, size, size, 10, 10);
                    gc.setStroke(Color.rgb(45, 45, 115));
                    gc.setLineWidth(2);
                    gc.strokeRoundRect(x, y, size, size, 10, 10);

                    gc.setFill(Color.rgb(35, 35, 90));
                    gc.fillRoundRect(x + 5, y + 5, size - 10, size - 10, 8, 8);

                    gc.setStroke(Color.rgb(100, 100, 220, 0.4));
                    gc.setLineWidth(1.5);
                    gc.strokeLine(x + 10, y + 10, x + size - 10, y + size - 10);
                    gc.strokeLine(x + size - 10, y + 10, x + 10, y + size - 10);

                    gc.setFill(Color.rgb(120, 120, 240, 0.25));
                    gc.fillOval(cx - size * 0.15, cy - size * 0.15, size * 0.3, size * 0.3);
                    gc.setStroke(Color.rgb(160, 160, 255, 0.5));
                    gc.strokeOval(cx - size * 0.15, cy - size * 0.15, size * 0.3, size * 0.3);
                }

                gc.setStroke(Color.rgb(200, 200, 200, 0.25));
                gc.setLineWidth(1.0);
                gc.strokeRoundRect(x, y, size, size, 10, 10);

                gc.restore();
            }
        }

        gc.setTextAlign(TextAlignment.LEFT);
        gc.setTextBaseline(VPos.BASELINE);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        gc.fillText("Moves: " + model.getMoves(), 20, 60);
        gc.fillText("Time: " + String.format("%.1f", model.getTimer()) + "s", 20, 85);

        gc.setFill(Color.rgb(70, 70, 150));
        gc.fillRoundRect(restartButtonX, restartButtonY, restartButtonWidth, restartButtonHeight, 10, 10);
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(2);
        gc.strokeRoundRect(restartButtonX, restartButtonY, restartButtonWidth, restartButtonHeight, 10, 10);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        gc.fillText("🔄 New Game", restartButtonX + 20, restartButtonY + 24);

        if (model.isGameOver()) {
            gc.setFill(Color.rgb(0, 0, 0, 0.75));
            gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

            gc.setFill(Color.GOLD);
            gc.setFont(Font.font("Arial", FontWeight.BOLD, 48));
            gc.fillText("🎉 YOU WIN!", canvas.getWidth()/2 - 180, canvas.getHeight()/2 - 40);

            gc.setFill(Color.WHITE);
            gc.setFont(Font.font("Arial", FontWeight.BOLD, 24));
            gc.fillText("Moves: " + model.getMoves() + "  Time: " + String.format("%.1f", model.getTimer()) + "s",
                    canvas.getWidth()/2 - 140, canvas.getHeight()/2 + 30);

            gc.setFill(Color.LIGHTGRAY);
            gc.setFont(Font.font("Arial", 18));
            gc.fillText("Click 'New Game' to play again", canvas.getWidth()/2 - 150, canvas.getHeight()/2 + 80);
        }
    }

    public boolean isRestartButtonClicked(double mouseX, double mouseY) {
        return mouseX >= restartButtonX && mouseX <= restartButtonX + restartButtonWidth &&
                mouseY >= restartButtonY && mouseY <= restartButtonY + restartButtonHeight;
    }

    public double getCanvasWidth() { return canvas.getWidth(); }
    public double getCanvasHeight() { return canvas.getHeight(); }
}
