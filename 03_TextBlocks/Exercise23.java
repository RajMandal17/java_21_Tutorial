/**
 * Exercise 23: JSON API Response Builder
 * Difficulty: Hard
 * 
 * Task: Build a complex JSON API response with nested structures.
 * 
 * Requirements:
 * 1. Create paginated response structure
 * 2. Include metadata, data array, and links
 * 3. Handle nested objects and arrays
 * 4. Proper escaping of special characters
 * 
 * Expected Output: Complete JSON API response with pagination
 */
public class Exercise23 {
    static class User {
        int id;
        String name;
        String email;
        String[] roles;
        
        User(int id, String name, String email, String[] roles) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.roles = roles;
        }
    }
    
    public static void main(String[] args) {
        User[] users = {
            new User(1, "Alice", "alice@example.com", new String[]{"admin", "user"}),
            new User(2, "Bob", "bob@example.com", new String[]{"user"}),
            new User(3, "Carol", "carol@example.com", new String[]{"moderator", "user"})
        };
        
        int page = 1;
        int pageSize = 10;
        int totalRecords = 50;
        
        // TODO: Build complete API response
        // Include: metadata, data array, pagination links
        StringBuilder json = new StringBuilder();
        
        System.out.println(json.toString());
    }
}
