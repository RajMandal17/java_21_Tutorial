/**
 * Exercise 16: Discount Calculator
 * Difficulty: Medium
 * 
 * Learn: Multi-tier calculations with yield
 */
public class Exercise16 {
    
    // TODO: Complete this method using switch expression with yield
    // Apply discount based on membership tier and purchase amount:
    // Gold: 20% if amount > 1000, else 15%
    // Silver: 15% if amount > 1000, else 10%
    // Bronze: 10% if amount > 1000, else 5%
    // None: 0%
    // Return final amount after discount
    public static double applyDiscount(String tier, double amount) {
        // Write your code here
        return amount;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(applyDiscount("Gold", 1500));    // Should print: 1200.0
        System.out.println(applyDiscount("Silver", 800));   // Should print: 720.0
        System.out.println(applyDiscount("Bronze", 1200));  // Should print: 1080.0
        System.out.println(applyDiscount("None", 500));     // Should print: 500.0
    }
}
