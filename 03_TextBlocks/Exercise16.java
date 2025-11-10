/**
 * Exercise 16: SQL with JOIN
 * Difficulty: Medium
 * 
 * Task: Create a complex SQL query with JOIN using text blocks.
 * 
 * Requirements:
 * 1. Include INNER JOIN
 * 2. Use WHERE clause with multiple conditions
 * 3. Use formatted() for dynamic table/column names
 * 4. Include GROUP BY and HAVING
 * 
 * Expected Output:
 * SELECT u.name, COUNT(o.id) as order_count
 * FROM users u
 * INNER JOIN orders o ON u.id = o.user_id
 * WHERE o.status = 'completed'
 *   AND o.created_at > '2025-01-01'
 * GROUP BY u.name
 * HAVING COUNT(o.id) > 5;
 */
public class Exercise16 {
    public static void main(String[] args) {
        String status = "completed";
        String startDate = "2025-01-01";
        int minOrders = 5;
        
        // TODO: Create complex SQL query
        String query = "";
        
        System.out.println(query);
    }
}
