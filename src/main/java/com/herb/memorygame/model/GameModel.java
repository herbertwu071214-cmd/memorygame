package com.herb.memorygame.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameModel {
    public enum Difficulty {
        EASY(4, 4),
        MEDIUM(4, 6),
        HARD(6, 6);

        private final int rows;
        private final int cols;
        Difficulty(int rows, int cols) { this.rows = rows; this.cols = cols; }
        public int getRows() { return rows; }
        public int getCols() { return cols; }
    }

    private Difficulty currentDifficulty;
    private int rows;
    private int cols;
    private double cellSize = 100;
    private Card[][] grid;
    private List<String> emojis;

    private Card firstSelected;
    private Card secondSelected;
    private int moves;
    private double timer;
    private boolean isGameOver;
    private boolean isProcessing;
    private double flipDelayTimer;
    private static final double FLIP_DELAY = 0.8;

    public GameModel() {
        this(Difficulty.EASY);
    }

    public GameModel(Difficulty difficulty) {
        this.currentDifficulty = difficulty;
        this.rows = difficulty.getRows();
        this.cols = difficulty.getCols();
        grid = new Card[rows][cols];
        emojis = List.of(
            "🍎", "🍌", "🍒", "🍇", "🍉", "🍊", "🍋", "🍓",
            "🍍", "🥥", "🥝", "🥑", "🍑", "🥭", "🍏", "🍐",
            "🫐", "🥕", "🌽", "🌶️", "🥦", "🍄"
        );
        resetGame();
    }

    public void setDifficulty(Difficulty difficulty) {
        this.currentDifficulty = difficulty;
        this.rows = difficulty.getRows();
        this.cols = difficulty.getCols();
        grid = new Card[rows][cols];
        resetGame();
    }

    public void resetGame() {
        populateAndShuffle();
        firstSelected = null;
        secondSelected = null;
        moves = 0;
        timer = 0;
        isGameOver = false;
        isProcessing = false;
        flipDelayTimer = 0;
    }

    private void populateAndShuffle() {
        int totalPairs = (rows * cols) / 2;
        List<String> deck = new ArrayList<>();
        for (int i = 0; i < totalPairs; i++) {
            String emoji = emojis.get(i % emojis.size());
            deck.add(emoji);
            deck.add(emoji);
        }
        Collections.shuffle(deck);

        int index = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new Card(deck.get(index++));
            }
        }
    }

    public Card getCard(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return grid[row][col];
        }
        return null;
    }

    public boolean selectCard(int row, int col) {
        Card card = getCard(row, col);
        if (card == null || card.isMatched() || card.isFaceUp() || isProcessing || isGameOver) {
            return false;
        }

        if (firstSelected == null) {
            firstSelected = card;
            card.setFaceUp(true);
            return true;
        } else if (secondSelected == null && card != firstSelected) {
            secondSelected = card;
            card.setFaceUp(true);
            moves++;
            return true;
        }
        return false;
    }

    public boolean areBothSelected() {
        return firstSelected != null && secondSelected != null;
    }

    public void checkMatch() {
        if (firstSelected != null && secondSelected != null) {
            if (firstSelected.getValue().equals(secondSelected.getValue())) {
                firstSelected.setMatched(true);
                secondSelected.setMatched(true);
                clearSelected();
                allMatched();
            } else {
                isProcessing = true;
                flipDelayTimer = FLIP_DELAY;
            }
        }
    }

    public void updateFlipDelay(double deltaTime) {
        if (isProcessing) {
            flipDelayTimer -= deltaTime;
            if (flipDelayTimer <= 0) {
                if (firstSelected != null && !firstSelected.isMatched()) {
                    firstSelected.setFaceUp(false);
                }
                if (secondSelected != null && !secondSelected.isMatched()) {
                    secondSelected.setFaceUp(false);
                }
                clearSelected();
                isProcessing = false;
            }
        }
    }

    public void updateFlipProgress(double deltaTime) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Card card = grid[r][c];
                if (card != null && card.getFlipProgress() < 1.0) {
                    card.setFlipProgress(Math.min(1.0, card.getFlipProgress() + deltaTime * 5.0));
                }
            }
        }
    }

    private void clearSelected() {
        firstSelected = null;
        secondSelected = null;
    }

    public void updateTimer(double deltaTime) {
        if (!isGameOver) {
            timer += deltaTime;
        }
    }

    public boolean allMatched() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!grid[r][c].isMatched()) {
                    return false;
                }
            }
        }
        isGameOver = true;
        return true;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public double getCellSize() { return cellSize; }
    public void setCellSize(double cellSize) { this.cellSize = cellSize; }
    public int getMoves() { return moves; }
    public double getTimer() { return timer; }
    public boolean isGameOver() { return isGameOver; }
    public boolean isProcessing() { return isProcessing; }
    public Difficulty getDifficulty() { return currentDifficulty; }
}

