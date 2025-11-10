/**
 * Exercise 29: GraphQL Client Implementation
 * Difficulty: Hard
 * 
 * Task: Build a GraphQL client with query building and result parsing.
 * 
 * Requirements:
 * 1. Build GraphQL queries programmatically
 * 2. Send POST requests to GraphQL endpoint
 * 3. Handle variables and fragments
 * 4. Parse nested response data
 * 5. Handle errors in GraphQL response
 * 
 * Expected Output:
 * Executing query: user(id: "123")
 * {
 *   "data": {
 *     "user": {
 *       "id": "123",
 *       "name": "John Doe",
 *       "posts": [
 *         {"title": "First Post", "likes": 42}
 *       ]
 *     }
 *   }
 * }
 * 
 * User: John Doe
 * Posts: 1
 * Total likes: 42
 */
import java.net.URI;
import java.net.http.*;
import java.util.*;

public class Exercise29 {
    static class GraphQLClient {
        private final HttpClient client;
        private final String endpoint;
        
        public GraphQLClient(String endpoint) {
            this.client = HttpClient.newHttpClient();
            this.endpoint = endpoint;
        }
        
        public GraphQLResponse execute(GraphQLQuery query) throws Exception {
            // TODO: Build JSON request body
            String requestBody = """
                {
                    "query": "%s",
                    "variables": %s
                }
                """.formatted(query.query, query.variablesJson());
            
            // TODO: Send POST request
            
            // TODO: Parse response
            
            return null;
        }
        
        record GraphQLQuery(String query, Map<String, Object> variables) {
            String variablesJson() {
                // TODO: Convert variables to JSON
                return "{}";
            }
        }
        
        record GraphQLResponse(Map<String, Object> data, List<GraphQLError> errors) {
            boolean hasErrors() {
                return errors != null && !errors.isEmpty();
            }
        }
        
        record GraphQLError(String message, List<Location> locations) {}
        record Location(int line, int column) {}
    }
    
    static class QueryBuilder {
        private final StringBuilder query = new StringBuilder();
        
        public QueryBuilder query(String name) {
            query.append("query ").append(name).append(" ");
            return this;
        }
        
        public QueryBuilder field(String name, String... subfields) {
            // TODO: Add field with subfields
            return this;
        }
        
        public String build() {
            return query.toString();
        }
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Build and execute GraphQL query
        // Use a public GraphQL API for testing
    }
}
