package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

import java.io.IOException;

public class SubmarineTest {
    @Test
    public void getAim_equalsZero() {
        Submarine submarine = new Submarine();
        assertEquals(0, submarine.getAim());
    }

    @Test
    public void getHorizontalPosition_equalsZero() {
        Submarine submarine = new Submarine();
        assertEquals(0, submarine.getHorizontalPosition());
    }

    @Test
    public void forward_increasesHorizontalPositionByOne() {
        Submarine submarine = new Submarine();
        submarine.forward(1);
        assertEquals(1, submarine.getHorizontalPosition());
    }

    @Test
    public void forward_increasesHorizontalPositionByTwo() {
        Submarine submarine = new Submarine();
        submarine.forward(2);
        assertEquals(2, submarine.getHorizontalPosition());
    }
    
    @Test
    public void forward_whenNoUnitsProvided_doesNotChangeHorizontalPosition() {
        Submarine submarine = new Submarine();
        submarine.forward(0);
        assertEquals(0, submarine.getHorizontalPosition());
    }

    @Test
    public void forward_decreasesHorizontalPosition() {
        Submarine submarine = new Submarine();
        submarine.forward(-1);
        assertEquals(-1, submarine.getHorizontalPosition());
    }

    @Test
    public void up_decreasesAimByOneUnit() {
        Submarine submarine = new Submarine();
        submarine.up(1);
        assertEquals(-1, submarine.getAim());
    }

    @Test
    public void up_givenThreeUnits_decreasesAimByThreeUnits() {
        Submarine submarine = new Submarine();
        submarine.up(3);
        assertEquals(-3, submarine.getAim());
    }

    @Test
    public void up_givenNegativeUnits_increasesAim() {
        Submarine submarine = new Submarine();
        submarine.up(-1);
        assertEquals(1, submarine.getAim());
    }
    
    @Test
    public void up_givenNoUnits_doesNotChangeAim() {
        Submarine submarine = new Submarine();
        submarine.up(0);
        assertEquals(0, submarine.getAim());
    }

    @Test
    public void down_givenNoUnits_doesNotChangeAim() {
        Submarine submarine = new Submarine();
        submarine.down(0);
        assertEquals(0, submarine.getAim());
    }

    @Test
    public void down_givenOneUnit_increasesAimByOneUnit() {
        Submarine submarine = new Submarine();
        submarine.down(1);
        assertEquals(1, submarine.getAim());
    }

    @Test
    public void down_givenNegativeUnits_decreasesAim() {
        Submarine submarine = new Submarine();
        submarine.down(-1);
        assertEquals(-1, submarine.getAim());
    }

    @Test
    public void controlPanel_givenNoTextFilePath_throwsIOException() {
        Submarine submarine = new Submarine();
        assertThrows(IOException.class, 
            () -> submarine.controlPanel(""));
    }

    @Test
    public void controlPanel_givenWrongFilePath_throwsIOException() {
        Submarine submarine = new Submarine();
        assertThrows(IOException.class, 
            () -> submarine.controlPanel("../resources/noFileHere.txt"));
    }
    
    @Test
    public void controlPanel_givenAnEmptyFile_returnsNoInstructionsProvidedMesssge() throws IOException {
        Submarine submarine = new Submarine();

        assertEquals("No instructions provided", 
        submarine.controlPanel("src/test/resources/testEmptyInstructions.txt"));
    }
    
    @Test
    public void controlPanel_givenFileWithOneInstruction_returnsSucessMessageWithAimTimesHorizontalPosition() throws IOException {
        Submarine submarine = new Submarine();

        assertEquals("Ahoy Captain your final position is 0", 
        submarine.controlPanel("src/test/resources/testInstructions.txt"));
    }
    
    @Test
    public void controlPanel_givenFileWithForwardInstruction_increasesHorizontalPositionOneUnit() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/testInstructions.txt");
        assertEquals(1, submarine.getHorizontalPosition());
    }

    @Test
    public void controlPanel_givenFileWithForwardInstruction_increasesHorizontalPositionTwoUnits() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/testForwardTwoInstruction.txt");
        assertEquals(2, submarine.getHorizontalPosition());
    }
    
    @Test
    public void controlPanel_givenFileWithNegativeForwardInstruction_decreasesHorizontalPositionTwoUnits() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/testForwardNegativeTwoInstruction.txt");
        assertEquals(-2, submarine.getHorizontalPosition());
    }

    @Test
    public void controlPanel_givenFileWithNegativeUpInstruction_increaseAimTwoUnits() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/testUpNegativeTwoInstruction.txt");
        assertEquals(2, submarine.getAim());
    }
    
    @Test
    public void controlPanel_givenFileWithDownInstruction_increaseAimTwoUnits() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/testDownTwoInstruction.txt");
        assertEquals(2, submarine.getAim());
    }
    
    @Test
    public void controlPanel_givenMultipleInputs_returnsDepthTimesHorizontalPosition() throws IOException {
        Submarine submarine = new Submarine();
        String result = submarine.controlPanel("src/test/resources/multipleInputs.txt");
        
        assertEquals("Ahoy Captain your final position is 900", result);
    }

    @Test
    public void controlPanel_givenMultipleInputs_calculatesHorizontalPosition() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/multipleInputs.txt");
        
        assertEquals(15, submarine.getHorizontalPosition());
    }

    @Test
    public void controlPanel_givenMultipleInputs_calculatesAim() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/multipleInputs.txt");
        
        assertEquals(10, submarine.getAim());
    }

    @Test
    public void controlPanel_givenFaultyInputs_doesNotChangeAim() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/faultyInputs.txt");
        
        assertEquals(0, submarine.getAim());
    }

    @Test
    public void controlPanel_givenFaultyInputs_doesNotChangeHorizontalPosition() throws IOException {
        Submarine submarine = new Submarine();
        submarine.controlPanel("src/test/resources/faultyInputs.txt");
        
        assertEquals(0, submarine.getHorizontalPosition());
    }

    @Test
    public void getDepth_submarineInitializedDepth_returnsZero() {
        Submarine submarine = new Submarine();
        assertEquals(0, submarine.getDepth());
    }

    @Test
    public void forward_whenAimIsZero_increasesdoesNotAffectDepth() {
        Submarine submarine = new Submarine();
        assertEquals(0, submarine.getDepth());
    }

    @Test
    public void forward_givenUnitOfOneAndSubmarineHasAimOne_increasesDepthByOne() {
        Submarine submarine = new Submarine();
        submarine.setAim(1);
        submarine.forward(1);
        assertEquals(1, submarine.getDepth());
    }

    @Test
    public void forward_givenUnitOfThreeAndSubmarineHasAimTwo_increasesDepthByAimTimesUnits() {
        Submarine submarine = new Submarine();
        submarine.setAim(2);
        submarine.forward(3);
        assertEquals(6, submarine.getDepth());
    }

    @Test
    public void forward_givenUnitOfThreeAndSubmarineHasAimNegativeTwo_decreasesDepthByAimTimesUnits() {
        Submarine submarine = new Submarine();
        submarine.setAim(-2);
        submarine.forward(3);
        assertEquals(-6, submarine.getDepth());
    }

    @Test
    public void forward_givenUnitsOfNegativeThreeAndSubmarineHasAimNegativeTwo_decreasesDepthByAimTimesUnits() {
        Submarine submarine = new Submarine();
        submarine.setAim(-2);
        submarine.forward(-3);
        assertEquals(6, submarine.getDepth());
    }

    @Test
    public void forward_whenAimIsZero_setsDepthToZero() {
        Submarine submarine = new Submarine();
        submarine.setAim(0);
        submarine.forward(3);
        assertEquals(0, submarine.getDepth());
    }

}
