/**
 * Exercise 21: Advanced String Interpolation
 * Difficulty: Hard
 * 
 * Task: Create a report generator with complex formatting and calculations.
 * 
 * Requirements:
 * 1. Generate a formatted financial report
 * 2. Include calculations within the template
 * 3. Use proper alignment and number formatting
 * 4. Handle multiple data items in a loop
 * 
 * Expected Output:
 * ============================================
 *           FINANCIAL REPORT Q4 2025
 * ============================================
 * Product          Units    Price    Total
 * --------------------------------------------
 * Laptop           150      $899.99  $134,998.50
 * Mouse            500      $29.99   $14,995.00
 * Keyboard         300      $79.99   $23,997.00
 * --------------------------------------------
 * GRAND TOTAL:                       $173,990.50
 * ============================================
 */
public class Exercise21 {
    static class Product {
        String name;
        int units;
        double price;
        
        Product(String name, int units, double price) {
            this.name = name;
            this.units = units;
            this.price = price;
        }
    }
    
    public static void main(String[] args) {
        Product[] products = {
            new Product("Laptop", 150, 899.99),
            new Product("Mouse", 500, 29.99),
            new Product("Keyboard", 300, 79.99)
        };
        
        String quarter = "Q4";
        int year = 2025;
        
        // TODO: Generate formatted report
        // Hint: Build the report string by iterating through products
        StringBuilder report = new StringBuilder();
        
        // TODO: Add header
        
        // TODO: Add product lines
        
        // TODO: Add footer with total
        
        System.out.println(report.toString());
    }
}
