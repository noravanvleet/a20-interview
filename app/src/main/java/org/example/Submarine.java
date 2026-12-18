package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Submarine {
    private int horizontalPosition = 0;
    private int aim = 0;
    private int depth = 0;

    public int getAim() {
        return aim;
    }
    
    public void setAim(int aim) {
        this.aim = aim;
    }

    public int getHorizontalPosition() {
        return horizontalPosition;
    }

    public int getDepth() {
        return depth;
    }

    public void forward(int units) {
        horizontalPosition += units;
        this.depth += units * this.aim;
    }

    public void up(int units) {
        aim -= units;
    }

    public void down(int units) {
        aim += units;
    }

    public String controlPanel(String instructionsFilePath) throws IOException {
        Path path = Path.of(instructionsFilePath);
        List<String> instructions = Files.readAllLines(path);
        
        if (instructions.isEmpty())
            return "No instructions provided";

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

        return "Ahoy Captain your final position is " + String.valueOf(this.depth * this.horizontalPosition);
    }
}