/**
 * Exercise 28: Test Data Generator
 * Difficulty: Hard
 * 
 * Task: Generate test data in multiple formats for automated testing.
 * 
 * Requirements:
 * 1. Generate SQL INSERT statements
 * 2. Generate JSON test fixtures
 * 3. Generate XML test data
 * 4. Use same source data for all formats
 * 
 * Expected Output: Test data in SQL, JSON, and XML formats
 */
public class Exercise28 {
    static class TestUser {
        int id;
        String username;
        String email;
        boolean active;
        
        TestUser(int id, String username, String email, boolean active) {
            this.id = id;
            this.username = username;
            this.email = email;
            this.active = active;
        }
    }
    
    public static void main(String[] args) {
        TestUser[] users = {
            new TestUser(1, "testuser1", "test1@example.com", true),
            new TestUser(2, "testuser2", "test2@example.com", false),
            new TestUser(3, "testuser3", "test3@example.com", true)
        };
        
        // TODO: Generate SQL INSERT statements
        StringBuilder sql = new StringBuilder();
        
        // TODO: Generate JSON test fixture
        StringBuilder json = new StringBuilder();
        
        // TODO: Generate XML test data
        StringBuilder xml = new StringBuilder();
        
        System.out.println("=== SQL ===");
        System.out.println(sql);
        System.out.println("\n=== JSON ===");
        System.out.println(json);
        System.out.println("\n=== XML ===");
        System.out.println(xml);
    }
}
