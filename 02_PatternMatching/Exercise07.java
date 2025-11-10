/**
 * Exercise 07: Array Pattern Matching
 * Difficulty: Easy
 * 
 * Learn: Handle arrays with pattern matching
 */
public class Exercise07 {
    
    // TODO: Complete this method using pattern matching
    // int[] -> return sum of all elements
    // String[] -> return count of elements
    // Object[] -> return length
    // Others -> return -1
    public static int processArray(Object obj) {
        // Write your code here
        return -1;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(processArray(new int[]{1, 2, 3, 4}));           // Should print: 10
        System.out.println(processArray(new String[]{"a", "b", "c"}));     // Should print: 3
        System.out.println(processArray(new Object[]{1, "a", 3.14}));      // Should print: 3
        System.out.println(processArray("Not an array"));                   // Should print: -1
    }
}
