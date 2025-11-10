/**
 * Exercise 05: Pattern Matching with Number Types
 * Difficulty: Easy
 * 
 * Learn: Distinguish between different numeric types
 */
public class Exercise05 {
    
    // TODO: Complete this method using pattern matching
    // Integer -> return value * 2
    // Double -> return value * 1.5
    // Long -> return value * 3
    // Others -> return 0.0
    public static double multiplyNumber(Object num) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(multiplyNumber(10));         // Should print: 20.0
        System.out.println(multiplyNumber(10.0));       // Should print: 15.0
        System.out.println(multiplyNumber(10L));        // Should print: 30.0
        System.out.println(multiplyNumber("10"));       // Should print: 0.0
    }
}
