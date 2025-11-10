/**
 * Exercise 01: Basic Pattern Matching with instanceof
 * Difficulty: Easy
 * 
 * Learn: Use pattern matching instead of traditional instanceof
 */
public class Exercise01 {
    
    // TODO: Complete this method using pattern matching for instanceof
    // If obj is a String, return its length
    // Otherwise return 0
    public static int getLength(Object obj) {
        // Write your code here
        return 0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getLength("Hello"));        // Should print: 5
        System.out.println(getLength("Java 21"));      // Should print: 7
        System.out.println(getLength(123));            // Should print: 0
        System.out.println(getLength(null));           // Should print: 0
    }
}
