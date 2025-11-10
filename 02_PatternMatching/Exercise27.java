/**
 * Exercise 27: SQL Query Pattern Matcher
 * Difficulty: Hard
 * 
 * Learn: Parse and validate SQL-like queries
 */
import java.util.*;

public class Exercise27 {
    
    sealed interface Query permits Select, Insert, Update, Delete {}
    record Select(String table, List<String> columns, String condition) implements Query {}
    record Insert(String table, Map<String, Object> values) implements Query {}
    record Update(String table, Map<String, Object> values, String condition) implements Query {}
    record Delete(String table, String condition) implements Query {}
    
    // TODO: Complete this method using pattern matching with guards
    // Validate queries and return validation message:
    // Select with null/empty table -> "Invalid: table required"
    // Select with empty columns -> "Invalid: columns required"
    // Insert with null/empty table -> "Invalid: table required"
    // Insert with empty values -> "Invalid: values required"
    // Update with null condition -> "Invalid: condition required for update"
    // Delete with null condition -> "Invalid: condition required for delete"
    // Valid queries -> "Valid: " + query type + " on " + table
    public static String validateQuery(Query query) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(validateQuery(new Select("users", List.of("name", "age"), "age > 18")));
        // Should print: Valid: Select on users
        
        System.out.println(validateQuery(new Select("", List.of("name"), "id = 1")));
        // Should print: Invalid: table required
        
        System.out.println(validateQuery(new Delete("users", null)));
        // Should print: Invalid: condition required for delete
    }
}
