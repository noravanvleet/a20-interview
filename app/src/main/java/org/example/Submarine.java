package org.example;

public class Submarine {
    private int horizontalPosition = 0;

    public int getDepth() {
        return 0;
    }

    public int getHorizontalPosition() {
        return horizontalPosition;
    }

    public void forward(int units) {
        horizontalPosition += units;
    }
}