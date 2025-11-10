/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import java.awt.event.ActionEvent;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author qhobo
 */
public class ProductSalesApplicationTest {
    
    public ProductSalesApplicationTest() {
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
     * Test of actionPerformed method, of class ProductSalesApplication.
     */
    @Test
    public void testActionPerformed() {
        System.out.println("actionPerformed");
        ActionEvent e = null;
        ProductSalesApplication instance = new ProductSalesApplication();
        instance.actionPerformed(e);
          }

    /**
     * Test of main method, of class ProductSalesApplication.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        ProductSalesApplication.main(args);
           }
    
}
