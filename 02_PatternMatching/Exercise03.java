/**
 * Exercise 03: Pattern Matching in Switch
 * Difficulty: Easy
 * 
 * Learn: Use pattern matching within switch expressions
 */
public class Exercise03 {
    
    // TODO: Complete this method using switch with pattern matching
    // String -> return "STRING"
    // Integer -> return "INTEGER"
    // Double -> return "DOUBLE"
    // default -> return "OTHER"
    public static String getTypeName(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getTypeName("Test"));    // Should print: STRING
        System.out.println(getTypeName(100));       // Should print: INTEGER
        System.out.println(getTypeName(3.14));      // Should print: DOUBLE
        System.out.println(getTypeName(true));      // Should print: OTHER
    }
}
