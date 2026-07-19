package com.herb.memorygame.model;

public class GameModel {
    private int rows = 4;
    private int cols = 4;
    private double cellSize = 100;


    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public double getCellSize() { return cellSize; }
    public void setCellSize(double cellSize) { this.cellSize = cellSize; }
}
