/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.part2poe;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class Part2POETest {
    
    public Part2POETest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class Part2POE.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Part2POE.main(args);
       
    }

    /**
     * Test of CheckMessageID method, of class Part2POE.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("CheckMessageID");
        Part2POE instance = new Part2POE(1,"+27123456789", "Welcome to QuickChat" );
        boolean expResult = true;
        boolean result = instance.CheckMessageID();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of checkreceiversPhoneNumber method, of class Part2POE.
     */
    @Test
    public void testCheckreceiversPhoneNumber() {
        System.out.println("checkreceiversPhoneNumber");
        Part2POE instance = new Part2POE(1,"+27123456789", "Welcome to QuickChat" );
        String expResult = "Phone number incorrectly entered";
        String result = instance.checkreceiversPhoneNumber();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of CheckLenghthOfMesaage method, of class Part2POE.
     */
    @Test
    public void testCheckLenghthOfMesaage() {
        System.out.println("CheckLenghthOfMesaage");
        Part2POE instance = new Part2POE(1,"+27123456789", "Welcome to QuickChat" );
        boolean expResult = false;
        boolean result = instance.CheckLenghthOfMesaage();
        assertEquals(expResult, result);
       
    }

    /**
     * Test of createMessageHash method, of class Part2POE.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        Part2POE instance = new Part2POE(1,"+27123456789", "Welcome to QuickChat" );
        String expResult = "";
        String result = instance.createMessageHash();
        assertEquals(expResult, result);
       
    }

    /**
     * Test of sentMessages method, of class Part2POE.
     */
    @Test
    public void testSentMessages() {
        System.out.println("sentMessages");
        int choice = 1;
        int totalMessageSent = 0;
        Part2POE instance = new Part2POE(1,"+27123456789", "Welcome to QuickChat");
        String expResult = "Message Sent Successfully";
        String result = instance.sentMessages(choice, totalMessageSent);
        assertEquals(expResult, result);
       
       
    }

    /**
     * Test of PrintMesages method, of class Part2POE.
     */
    @Test
    public void testPrintMesages() {
        System.out.println("PrintMesages");
        Part2POE instance = new Part2POE(2, "+27123456789", "Welcome to QuickChat");
        String expResult = "";
        String result = instance.PrintMesages();
        assertEquals(expResult, result);
       
        
    }

    /**
     * Test of totalMessagesSent method, of class Part2POE.
     */
    @Test
    public void testTotalMessagesSent() {
        System.out.println("totalMessagesSent");
        Part2POE instance = new Part2POE(1, "+27123456789", "Hello Welcome To QuickChat");
        instance.totalMessagesSent(1);
       
        
    }
    
}
