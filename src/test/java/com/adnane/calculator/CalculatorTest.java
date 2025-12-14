package com.adnane.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest{
    Calculator cal ;
    @BeforeEach
    void initializeCalculator() {
        cal = new Calculator();
        System.out.println("@BeforeEach: Calculator initialized.");
    }
    @AfterEach
    void cleanUpCalculator() {
        cal = null;
        System.out.println("@AfterEach: Calculator cleaned up.");
    }
    @Test
    public void testAddition (){
        //Calculator cal = new Calculator() ;
        int ad = cal.add(5,5);
        assertEquals(10,ad,"5+5 doit egal a 10");
    }
    @Test
    public void testDevide (){
        //Calculator cal = new Calculator() ;
        int dev = cal.divide(5,5);
        assertEquals(1,dev,"5/5 doit egal a 1");
    }

}