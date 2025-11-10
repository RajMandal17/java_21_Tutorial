/**
 * Exercise 30: Record-Based DSL (Domain-Specific Language)
 * Difficulty: Hard
 * 
 * Task: Create a fluent DSL for building complex record structures.
 * 
 * Requirements:
 * 1. Create records for a query DSL
 * 2. Implement builder with fluent API
 * 3. Support chaining and nesting
 * 4. Convert DSL to executable query
 * 
 * Expected Output:
 * Query: SELECT name, age FROM users WHERE (age > 18 AND city = 'Boston') OR (status = 'premium') ORDER BY name ASC LIMIT 10
 * 
 * Results:
 * - Alice, 25
 * - Bob, 30
 * - Carol, 22
 */
import java.util.*;

public class Exercise30 {
    // TODO: Define query component records
    sealed interface QueryComponent permits Select, From, Where, OrderBy, Limit {}
    
    record Select(List<String> fields) implements QueryComponent {}
    record From(String table) implements QueryComponent {}
    record Where(Condition condition) implements QueryComponent {}
    record OrderBy(String field, Direction direction) implements QueryComponent {}
    record Limit(int count) implements QueryComponent {}
    
    enum Direction { ASC, DESC }
    
    // TODO: Define condition records
    sealed interface Condition permits And, Or, Equals, GreaterThan, LessThan {}
    
    // TODO: Define Query record
    record Query(List<QueryComponent> components) {
        public String toSQL() {
            // TODO: Convert to SQL string
            return "";
        }
    }
    
    // TODO: Implement QueryBuilder
    static class QueryBuilder {
        private final List<QueryComponent> components = new ArrayList<>();
        
        public QueryBuilder select(String... fields) {
            // TODO: Add select
            return this;
        }
        
        public QueryBuilder from(String table) {
            // TODO: Add from
            return this;
        }
        
        public WhereBuilder where() {
            // TODO: Start where clause
            return new WhereBuilder(this);
        }
        
        public QueryBuilder orderBy(String field, Direction direction) {
            // TODO: Add order by
            return this;
        }
        
        public QueryBuilder limit(int count) {
            // TODO: Add limit
            return this;
        }
        
        public Query build() {
            return new Query(new ArrayList<>(components));
        }
        
        // TODO: Implement WhereBuilder for condition chaining
        static class WhereBuilder {
            // TODO: Implement fluent condition building
        }
    }
    
    public static void main(String[] args) {
        // TODO: Build complex query using DSL
        Query query = new QueryBuilder()
                .select("name", "age")
                .from("users")
                // .where()... chain conditions
                .orderBy("name", Direction.ASC)
                .limit(10)
                .build();
        
        System.out.println("Query: " + query.toSQL());
    }
}
