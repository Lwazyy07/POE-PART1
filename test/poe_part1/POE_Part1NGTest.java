/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package poe_part1;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_Lab
 */
public class POE_Part1NGTest {
    
    public POE_Part1NGTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
    }

    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        POE_Part1.main(args);
        
    }

    @Test
    public void testDisplayMessageDetails() {
        System.out.println("displayMessageDetails");
        Messages message = null;
        POE_Part1.displayMessageDetails(message);
        
    }

    @Test
    public void testMessageOperation() {
        System.out.println("MessageOperation");
        POE_Part1.MessageOperation();
       
    }
    
}
