/**
 * Exercise 25: Advanced Pattern Matching - Nested Records
 * Difficulty: Hard
 * 
 * Task: Use nested record patterns for complex data structures.
 * 
 * Requirements:
 * 1. Create nested record structure for JSON-like data
 * 2. Use nested patterns to extract deeply nested values
 * 3. Handle optional fields
 * 4. Transform nested structures
 * 
 * Expected Output:
 * User name: Alice Johnson
 * User street: 123 Main St
 * User city: Boston
 * Alternate contact: bob@example.com
 */
import java.util.*;

public class Exercise25 {
    // TODO: Define nested record structure
    record User(String name, Address address, Contact contact) {}
    record Address(String street, String city, String zipCode) {}
    record Contact(String email, Optional<String> phone, Optional<String> alternateEmail) {}
    
    public static void printUserDetails(User user) {
        // TODO: Use nested pattern matching
        // Extract and print nested fields
    }
    
    public static void main(String[] args) {
        // TODO: Create nested user structure
        
        // TODO: Use pattern matching to extract values
    }
}
