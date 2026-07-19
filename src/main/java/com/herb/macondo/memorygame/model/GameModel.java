package com.herb.memorygame.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameModel {
    private int rows = 4;
    private int cols = 4;
    private double cellSize = 100;
    private Card[][] grid;
    private List<String> emojis;

    public GameModel() {
        emojis = List.of("🍎", "🍌", "🍒", "🍇", "🍉", "🍊", "🍋", "🍓");
        grid = new Card[rows][cols];
        populateAndShuffle();
    }

    private void populateAndShuffle() {
        List<String> deck = new ArrayList<>();
        for (String emoji : emojis) {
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

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public double getCellSize() { return cellSize; }
    public void setCellSize(double cellSize) { this.cellSize = cellSize; }
}
