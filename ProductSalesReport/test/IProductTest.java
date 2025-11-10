import org.junit.Test;
import static org.junit.Assert.*;

public class IProductTest {

    private final ProductSales ps = new ProductSales();

    // Same sales data used in the main program
    private final int[][] salesData = {
            {300, 150, 700},  // Year 1
            {250, 200, 600}   // Year 2
    };

    @Test
    public void testTotalSales() {
        int expected = 2200;  // (300 + 150 + 700 + 250 + 200 + 600)
        int actual = ps.TotalSales(salesData);
        assertEquals(expected, actual);
    }

    @Test
    public void testAverageSales() {
        double expected = 2200.0 / 6;  // total / number of sales = 366.67
        double actual = ps.AverageSales(salesData);
        assertEquals(expected, actual, 0.01);  // tolerance for floating-point comparison
    }

    @Test
    public void testMaxSale() {
        int expected = 700;  // highest sale in dataset
        int actual = ps.MaxSale(salesData);
        assertEquals(expected, actual);
    }

    @Test
    public void testMinSale() {
        int expected = 150;  // smallest sale in dataset
        int actual = ps.MinSale(salesData);
        assertEquals(expected, actual);
    }
}
