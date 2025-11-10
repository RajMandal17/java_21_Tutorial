/**
 * Exercise 08: Boolean Pattern Logic
 * Difficulty: Easy
 * 
 * Learn: Use pattern matching for boolean logic
 */
public class Exercise08 {
    
    // TODO: Complete this method using pattern matching
    // Boolean true -> return "YES"
    // Boolean false -> return "NO"
    // String "true" (case insensitive) -> return "YES"
    // String "false" (case insensitive) -> return "NO"
    // Integer 1 -> return "YES"
    // Integer 0 -> return "NO"
    // Others -> return "UNKNOWN"
    public static String toBooleanString(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(toBooleanString(true));        // Should print: YES
        System.out.println(toBooleanString(false));       // Should print: NO
        System.out.println(toBooleanString("TRUE"));      // Should print: YES
        System.out.println(toBooleanString(1));           // Should print: YES
        System.out.println(toBooleanString(0));           // Should print: NO
        System.out.println(toBooleanString("maybe"));     // Should print: UNKNOWN
    }
}
