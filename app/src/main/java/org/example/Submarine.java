package org.example;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Submarine {
    private int horizontalPosition = 0;
    private int depth = 0;

    public int getDepth() {
        return depth;
    }

    public int getHorizontalPosition() {
        return horizontalPosition;
    }

    public void forward(int units) {
        horizontalPosition += units;
    }
    public void up(int units) {
        depth -= units;
    }

    public void down(int units) {
        depth += units;
    }

    public void controlPanel(String instructionsFilePath) throws IllegalArgumentException, IOException {
        if (instructionsFilePath.isEmpty())
            throw new IllegalArgumentException("No file path provided");

        List<String> instructions = Files.readAllLines(Path.of(instructionsFilePath));
        
    }
}