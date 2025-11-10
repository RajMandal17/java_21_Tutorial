/**
 * Exercise 25: Complex Order Processing
 * Difficulty: Hard
 * 
 * Learn: Business logic with nested patterns and guards
 */
import java.util.*;

public class Exercise25 {
    
    record Customer(String name, String tier, int loyaltyPoints) {}  // tier: Gold, Silver, Bronze
    record Item(String name, double price, String category) {}
    record Order(Customer customer, List<Item> items, String promoCode) {}
    
    // TODO: Complete this method using pattern matching with guards
    // Calculate final price with discounts:
    // 1. Base price = sum of all item prices
    // 2. Apply tier discount: Gold=20%, Silver=10%, Bronze=5%
    // 3. Category discounts: Electronics=5% extra, Clothing=3% extra
    // 4. Promo codes: "SAVE10"=10% off, "SAVE20"=20% off
    // 5. Loyalty: If points > 1000, additional 5% off
    // Return final price rounded to 2 decimals
    public static double calculateOrderTotal(Order order) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        Customer customer = new Customer("Alice", "Gold", 1500);
        List<Item> items = List.of(
            new Item("Laptop", 1000, "Electronics"),
            new Item("Mouse", 50, "Electronics")
        );
        Order order = new Order(customer, items, "SAVE10");
        
        System.out.println(calculateOrderTotal(order));  
        // Base: 1050, Tier(20%): 840, Category(5%): 798, Promo(10%): 718.2, Loyalty(5%): 682.29
        // Should print: 682.29
    }
}
