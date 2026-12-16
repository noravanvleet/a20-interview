package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class SubmarineTest {
    @Test
    public void depthEqualsZero() {
        Submarine submarine = new Submarine();
        assertEquals(0, submarine.getDepth());
    }

    @Test
    public void horizontalPositionEqualsZero() {
        Submarine submarine = new Submarine();
        assertEquals(0, submarine.getHorizontalPosition());
    }
}
