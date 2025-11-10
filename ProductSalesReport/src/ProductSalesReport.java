public class ProductSalesReport {
    public static void main(String[] args) {
        int[][] productSales = {
            {300, 150, 700},  // Year 1
            {250, 200, 600}   // Year 2
        };

        ProductSales ps = new ProductSales();         //calling the constructor

        int total = ps.TotalSales(productSales);      // for the total
        double avg = ps.AverageSales(productSales);   // for the average 
        int max = ps.MaxSale(productSales);           // for the maximum sales 
        int min = ps.MinSale(productSales);          //for the minimum sales

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("----------------------------");
        System.out.println("Total sales:    " + total);
        System.out.printf("Average sales:  %.0f%n", avg);
        System.out.println("Maximum sale:   " + max);
        System.out.println("Minimum sale:   " + min);
        System.out.println("----------------------------");
    }
}
