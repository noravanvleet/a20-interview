package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class SubmarineTest {
    @Test
    public void getDepth_equalsZero() {
        Submarine submarine = new Submarine();
        assertEquals(0, submarine.getDepth());
    }

    @Test
    public void getHorizontalPosition_equalsZero() {
        Submarine submarine = new Submarine();
        assertEquals(0, submarine.getHorizontalPosition());
    }

    @Test
    public void forward_increasesHorizontalPositionByOne() {
        Submarine submarine = new Submarine();
        submarine.forward();
        assertEquals(1, submarine.getHorizontalPosition());
    }
}
