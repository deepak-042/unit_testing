package com.deepak.testing_demo.Service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class calculatorServiceTest {

    @Test
    public void testadd(){
        calculatorService calculatorService = new calculatorService();
        int res = calculatorService.add(2,4);
        assertEquals(6,res);
    }
    @Test
    public void testisEven(){
        calculatorService calculatorService = new calculatorService();
        boolean res = calculatorService.isEven(5);
        assertTrue(res);
    }
    @Test
    public void testCalculator(){
        calculatorService calculatorService = new calculatorService();
        calculatorService calculatorService1 = new calculatorService();
        assertNotSame(calculatorService , calculatorService1);
    }

}
