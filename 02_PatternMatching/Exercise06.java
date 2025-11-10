/**
 * Exercise 06: Collection Type Detection
 * Difficulty: Easy
 * 
 * Learn: Pattern match with collection types
 */
import java.util.*;

public class Exercise06 {
    
    // TODO: Complete this method using pattern matching
    // List -> return "List with " + size + " elements"
    // Set -> return "Set with " + size + " elements"
    // Map -> return "Map with " + size + " entries"
    // Others -> return "Not a collection"
    public static String describeCollection(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(describeCollection(List.of(1, 2, 3)));           // Should print: List with 3 elements
        System.out.println(describeCollection(Set.of("a", "b")));           // Should print: Set with 2 elements
        System.out.println(describeCollection(Map.of("key", "value")));     // Should print: Map with 1 entries
        System.out.println(describeCollection("Not a collection"));         // Should print: Not a collection
    }
}
