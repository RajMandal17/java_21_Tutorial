/**
 * Exercise 12: Complex Calculation with Yield
 * Difficulty: Medium
 * 
 * Learn: Perform complex calculations inside case blocks
 */
public class Exercise12 {
    
    // TODO: Complete this method using switch expression with yield
    // Calculate shipping cost based on zone and weight:
    // Zone A: $5 + ($2 per kg), Zone B: $7 + ($3 per kg), Zone C: $10 + ($4 per kg)
    public static double calculateShipping(String zone, int weightKg) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(calculateShipping("A", 5));  // Should print: 15.0
        System.out.println(calculateShipping("B", 3));  // Should print: 16.0
        System.out.println(calculateShipping("C", 2));  // Should print: 18.0
    }
}
