package org.example;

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

    public String controlPanel(String instructionsFilePath) throws IOException {
        Path path = Path.of(instructionsFilePath);
        List<String> instructions = Files.readAllLines(path);
        
        if (instructions.isEmpty())
            return "No instructions provided";

        List<Integer> moveUnits = instructions.stream().map(instruction -> Integer.parseInt(instruction.split(" ")[1])).toList();

        forward(moveUnits.get(0));
        return "Ahoy Captain";
    }
}