/**
 * Exercise 27: GraphQL Query Builder
 * Difficulty: Hard
 * 
 * Task: Build complex GraphQL queries with variables and fragments.
 * 
 * Requirements:
 * 1. Create query with variables
 * 2. Include fragments for reusable fields
 * 3. Nested selections
 * 4. Multiple operations in one document
 * 
 * Expected Output: Valid GraphQL query document
 */
public class Exercise27 {
    public static void main(String[] args) {
        String userId = "user123";
        int first = 10;
        
        // TODO: Generate GraphQL query with:
        // - Query variables
        // - Fragment definitions
        // - Nested field selections
        // - Multiple queries
        String graphqlQuery = """
            # TODO: Add query with variables
            # TODO: Add fragment for user fields
            # TODO: Add nested selections (user -> posts -> comments)
            """;
        
        System.out.println(graphqlQuery);
    }
}
