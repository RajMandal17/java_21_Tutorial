/**
 * Exercise 09: Exception Type Handler
 * Difficulty: Easy
 * 
 * Learn: Pattern match with exception types
 */
public class Exercise09 {
    
    // TODO: Complete this method using pattern matching
    // NullPointerException -> return "Null value error"
    // IllegalArgumentException -> return "Invalid argument"
    // ArithmeticException -> return "Math error"
    // Other Exception -> return "General error"
    // Not an exception -> return "Not an error"
    public static String getErrorMessage(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getErrorMessage(new NullPointerException()));          // Should print: Null value error
        System.out.println(getErrorMessage(new IllegalArgumentException()));      // Should print: Invalid argument
        System.out.println(getErrorMessage(new ArithmeticException()));           // Should print: Math error
        System.out.println(getErrorMessage(new RuntimeException()));              // Should print: General error
        System.out.println(getErrorMessage("Not an error"));                      // Should print: Not an error
    }
}
