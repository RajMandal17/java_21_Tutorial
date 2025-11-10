/**
 * Exercise 13: String Content Analyzer
 * Difficulty: Medium
 * 
 * Learn: Pattern matching with string methods
 */
public class Exercise13 {
    
    // TODO: Complete this method using guarded patterns
    // String starts with uppercase letter -> "Capitalized"
    // String is all uppercase -> "ALL CAPS"
    // String contains only digits -> "Numeric string"
    // String is empty -> "Empty"
    // String -> "Other string"
    // Not string -> "Not a string"
    public static String analyzeString(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(analyzeString("Hello"));          // Should print: Capitalized
        System.out.println(analyzeString("HELLO"));          // Should print: ALL CAPS
        System.out.println(analyzeString("12345"));          // Should print: Numeric string
        System.out.println(analyzeString(""));               // Should print: Empty
        System.out.println(analyzeString("hello"));          // Should print: Other string
    }
}
