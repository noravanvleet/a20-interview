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

        processIntructions(instructions);

        return "Ahoy Captain your final position is " + String.valueOf(this.depth * this.horizontalPosition);
    }

    private void processIntructions(List<String> instructions) {
        for (String instruction: instructions) {
            String direction = instruction.split(" ")[0];
            int units = Integer.parseInt(instruction.split(" ")[1]);

            if(direction.equals("forward")) {
                forward(units);
            } else if(direction.equals("up")) {
                up(units);
            } else if (direction.equals("down")) {
                down(units);
            }
        }
    }
}