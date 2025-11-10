/**
 * Exercise 14: Currency Converter
 * Difficulty: Medium
 * 
 * Learn: Use switch for conversion calculations
 */
public class Exercise14 {
    
    // TODO: Complete this method using switch expression with yield
    // Convert USD to other currencies:
    // EUR: 0.85, GBP: 0.73, JPY: 110.0, INR: 74.5
    // Return converted amount rounded to 2 decimal places
    public static double convertCurrency(double usdAmount, String targetCurrency) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(convertCurrency(100, "EUR"));  // Should print: 85.0
        System.out.println(convertCurrency(100, "INR"));  // Should print: 7450.0
        System.out.println(convertCurrency(50, "GBP"));   // Should print: 36.5
    }
}
