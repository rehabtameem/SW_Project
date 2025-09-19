/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author org
 */
public class BankSystemUITest {
    
    public BankSystemUITest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of Check_Login method, of class BankSystemUI.
     */
    @Test
    public void testCheck_Login() {
        System.out.println("Check_Login");
        String username = "sara";
        String password = "Qwerty99";
        BankSystemUI instance = new BankSystemUI();
        boolean expResult = true;
        boolean result = instance.Check_Login(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of calculateAnnualInterest method, of class BankSystemUI.
     */
    @Test
    public void testCalculateAnnualInterest() {
        System.out.println("calculateAnnualInterest");
        double principal = 10000.0;
        double interestRate = 10.0;
        BankSystemUI instance = new BankSystemUI();
        double expResult = 0.10;
        double result = instance.calculateAnnualInterest(principal, interestRate);
        assertEquals(expResult, result, 0.0);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class BankSystemUI.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        BankSystemUI.main(args);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    
}
