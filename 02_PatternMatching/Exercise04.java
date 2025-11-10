/**
 * Exercise 04: Null Handling with Pattern Matching
 * Difficulty: Easy
 * 
 * Learn: Handle null cases in switch pattern matching
 */
public class Exercise04 {
    
    // TODO: Complete this method using switch with pattern matching
    // null -> return "NULL"
    // String -> return "String: " + value
    // Integer -> return "Integer: " + value
    // default -> return "Other type"
    public static String handleNull(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(handleNull(null));       // Should print: NULL
        System.out.println(handleNull("Hello"));    // Should print: String: Hello
        System.out.println(handleNull(42));         // Should print: Integer: 42
    }
}
