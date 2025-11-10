/**
 * Exercise 02: Pattern Matching with Multiple Types
 * Difficulty: Easy
 * 
 * Learn: Handle multiple types with pattern matching
 */
public class Exercise02 {
    
    // TODO: Complete this method using pattern matching for instanceof
    // If obj is String, return "Text: " + string value
    // If obj is Integer, return "Number: " + integer value
    // Otherwise return "Unknown type"
    public static String describeObject(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(describeObject("Hello"));    // Should print: Text: Hello
        System.out.println(describeObject(42));         // Should print: Number: 42
        System.out.println(describeObject(3.14));       // Should print: Unknown type
    }
}
