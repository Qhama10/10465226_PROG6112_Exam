/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package productsalesapplication;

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
public class IProductSalesTest {
    
    public IProductSalesTest() {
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
     * Test of GetProductSales method, of class IProductSales.
     */
    @Test
    public void testGetProductSales() {
        System.out.println("GetProductSales");
        IProductSales instance = new IProductSalesImpl();
        int[][] expResult = null;
        int[][] result = instance.GetProductSales();
        assertArrayEquals(expResult, result);
       
    }

    /**
     * Test of GetTotalSales method, of class IProductSales.
     */
    @Test
    public void testGetTotalSales() {
        System.out.println("GetTotalSales");
        IProductSales instance = new IProductSalesImpl();
        int expResult = 0;
        int result = instance.GetTotalSales();
        assertEquals(expResult, result);
      
    }

    /**
     * Test of GetSalesOverLimit method, of class IProductSales.
     */
    @Test
    public void testGetSalesOverLimit() {
        System.out.println("GetSalesOverLimit");
        IProductSales instance = new IProductSalesImpl();
        int expResult = 0;
        int result = instance.GetSalesOverLimit();
        assertEquals(expResult, result);
       
    }

    /**
     * Test of GetSalesUnderLimit method, of class IProductSales.
     */
    @Test
    public void testGetSalesUnderLimit() {
        System.out.println("GetSalesUnderLimit");
        IProductSales instance = new IProductSalesImpl();
        int expResult = 0;
        int result = instance.GetSalesUnderLimit();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of GetProductsProcessed method, of class IProductSales.
     */
    @Test
    public void testGetProductsProcessed() {
        System.out.println("GetProductsProcessed");
        IProductSales instance = new IProductSalesImpl();
        int expResult = 0;
        int result = instance.GetProductsProcessed();
        assertEquals(expResult, result);
       
    }

    /**
     * Test of GetAverageSales method, of class IProductSales.
     */
    @Test
    public void testGetAverageSales() {
        System.out.println("GetAverageSales");
        IProductSales instance = new IProductSalesImpl();
        double expResult = 0.0;
        double result = instance.GetAverageSales();
        assertEquals(expResult, result, 0);
        
    }

    public class IProductSalesImpl implements IProductSales {

        public int[][] GetProductSales() {
            return null;
        }

        public int GetTotalSales() {
            return 0;
        }

        public int GetSalesOverLimit() {
            return 0;
        }

        public int GetSalesUnderLimit() {
            return 0;
        }

        public int GetProductsProcessed() {
            return 0;
        }

        public double GetAverageSales() {
            return 0.0;
        }
    }
    
}
