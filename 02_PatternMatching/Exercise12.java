/**
 * Exercise 12: Number Range Classifier
 * Difficulty: Medium
 * 
 * Learn: Complex guarded patterns with numeric ranges
 */
public class Exercise12 {
    
    // TODO: Complete this method using guarded patterns
    // Integer in range [1-10] -> "Single digit"
    // Integer in range [11-99] -> "Double digit"
    // Integer in range [100-999] -> "Triple digit"
    // Integer >= 1000 -> "Large number"
    // Integer <= 0 -> "Non-positive"
    // Others -> "Not an integer"
    public static String classifyNumber(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(classifyNumber(5));       // Should print: Single digit
        System.out.println(classifyNumber(42));      // Should print: Double digit
        System.out.println(classifyNumber(365));     // Should print: Triple digit
        System.out.println(classifyNumber(1500));    // Should print: Large number
        System.out.println(classifyNumber(-5));      // Should print: Non-positive
    }
}
