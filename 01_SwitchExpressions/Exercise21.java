/**
 * Exercise 21: Tax Calculator with Multiple Brackets
 * Difficulty: Hard
 * 
 * Learn: Complex tax calculations with progressive rates
 */
public class Exercise21 {
    
    // TODO: Complete this method using switch expression with yield
    // Calculate income tax for different countries:
    // USA: 0-10k: 10%, 10k-40k: 12%, 40k+: 22%
    // UK: 0-12.5k: 0%, 12.5k-50k: 20%, 50k+: 40%
    // India: 0-2.5L: 0%, 2.5L-5L: 5%, 5L-10L: 20%, 10L+: 30%
    // Calculate progressive tax (not flat rate on entire income)
    public static double calculateTax(String country, double income) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(calculateTax("USA", 50000));     // Should print: 6600.0
        System.out.println(calculateTax("UK", 30000));      // Should print: 3500.0
        System.out.println(calculateTax("India", 600000));  // Should print: 37500.0
    }
}
