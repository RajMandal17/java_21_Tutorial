/**
 * Exercise 27: API Client Library Builder
 * Difficulty: Hard
 * 
 * Task: Build a complete REST API client library with fluent interface.
 * 
 * Requirements:
 * 1. Fluent builder for requests
 * 2. Automatic JSON serialization/deserialization
 * 3. Error handling with custom exceptions
 * 4. Request/response interceptors
 * 5. Pagination support
 * 6. Rate limiting
 * 
 * Expected Output:
 * Fetching users page 1...
 * Found 10 users
 * Fetching users page 2...
 * Found 10 users
 * Total users fetched: 20
 * 
 * Creating user: John Doe
 * User created with ID: 123
 * 
 * Rate limit: 2 requests remaining
 */
import java.net.URI;
import java.net.http.*;
import java.util.*;
import java.util.concurrent.*;

public class Exercise27 {
    static class ApiClient {
        private final HttpClient client;
        private final String baseUrl;
        private final Map<String, String> defaultHeaders;
        private final List<RequestInterceptor> interceptors;
        
        public ApiClient(String baseUrl) {
            this.client = HttpClient.newHttpClient();
            this.baseUrl = baseUrl;
            this.defaultHeaders = new HashMap<>();
            this.interceptors = new ArrayList<>();
        }
        
        public RequestBuilder get(String path) {
            return new RequestBuilder(this, "GET", path);
        }
        
        public RequestBuilder post(String path) {
            return new RequestBuilder(this, "POST", path);
        }
        
        // TODO: Implement RequestBuilder class
        static class RequestBuilder {
            private final ApiClient client;
            private final String method;
            private final String path;
            private final Map<String, String> headers = new HashMap<>();
            private final Map<String, String> queryParams = new HashMap<>();
            private String body;
            
            RequestBuilder(ApiClient client, String method, String path) {
                this.client = client;
                this.method = method;
                this.path = path;
            }
            
            public RequestBuilder header(String name, String value) {
                // TODO: Add header
                return this;
            }
            
            public RequestBuilder query(String name, String value) {
                // TODO: Add query parameter
                return this;
            }
            
            public RequestBuilder body(String json) {
                // TODO: Set body
                return this;
            }
            
            public <T> CompletableFuture<ApiResponse<T>> execute(Class<T> responseType) {
                // TODO: Build and send request
                // TODO: Parse response
                return null;
            }
        }
        
        record ApiResponse<T>(int status, T data, Map<String, List<String>> headers) {}
        
        interface RequestInterceptor {
            HttpRequest intercept(HttpRequest request);
        }
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Demonstrate API client usage
    }
}
