/**
 * Exercise 11: Guarded Pattern - Basic
 * Difficulty: Medium
 * 
 * Learn: Use when clause for conditional pattern matching
 */
public class Exercise11 {
    
    // TODO: Complete this method using guarded patterns (when clause)
    // String with length > 10 -> "Long string"
    // String with length > 5 -> "Medium string"
    // String -> "Short string"
    // Integer > 100 -> "Large number"
    // Integer -> "Small number"
    // Others -> "Unknown"
    public static String categorize(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(categorize("Hello World!!!"));    // Should print: Long string
        System.out.println(categorize("Hello"));             // Should print: Short string
        System.out.println(categorize(150));                 // Should print: Large number
        System.out.println(categorize(50));                  // Should print: Small number
    }
}
