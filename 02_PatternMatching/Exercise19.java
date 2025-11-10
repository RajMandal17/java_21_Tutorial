/**
 * Exercise 19: Optional Value Handler
 * Difficulty: Medium
 * 
 * Learn: Pattern matching with Optional
 */
import java.util.Optional;

public class Exercise19 {
    
    // TODO: Complete this method using pattern matching
    // Handle different scenarios:
    // - If obj is Optional and present: return "Value: " + the value
    // - If obj is Optional and empty: return "Empty Optional"
    // - If obj is not Optional but not null: return "Direct value: " + obj
    // - If obj is null: return "Null"
    public static String handleOptional(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(handleOptional(Optional.of("Hello")));      // Should print: Value: Hello
        System.out.println(handleOptional(Optional.empty()));          // Should print: Empty Optional
        System.out.println(handleOptional("Direct"));                  // Should print: Direct value: Direct
        System.out.println(handleOptional(null));                      // Should print: Null
    }
}
