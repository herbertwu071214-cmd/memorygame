package com.herb.memorygame.model;

public class Card {
    private String value;
    private boolean faceUp;
    private boolean matched;
    private double flipProgress = 1.0;

    public Card(String value) {
        this.value = value;
        this.faceUp = false;
        this.matched = false;
        this.flipProgress = 1.0;
    }

    public String getValue() { return value; }
    public boolean isFaceUp() { return faceUp; }
    public boolean isMatched() { return matched; }

    public void setFaceUp(boolean faceUp) {
        if (this.faceUp != faceUp) {
            this.faceUp = faceUp;
            this.flipProgress = 0.0;
        }
    }
    public void setMatched(boolean matched) { this.matched = matched; }
    public void flip() { setFaceUp(!faceUp); }

    public double getFlipProgress() { return flipProgress; }
    public void setFlipProgress(double flipProgress) { this.flipProgress = flipProgress; }
}

