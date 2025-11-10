/**
 * Exercise 20: Request Interceptor Pattern
 * Difficulty: Medium
 * 
 * Task: Implement request/response interceptor for logging and modification.
 * 
 * Requirements:
 * 1. Create wrapper around HttpClient
 * 2. Log all requests and responses
 * 3. Add automatic headers (API key, timestamp)
 * 4. Measure request duration
 * 
 * Expected Output:
 * [REQUEST] GET https://jsonplaceholder.typicode.com/posts/1
 * [HEADERS] X-API-Key: secret123, X-Timestamp: 1699564800
 * [RESPONSE] 200 OK (234ms)
 * [BODY] {"userId": 1, "id": 1, ...}
 */
import java.net.URI;
import java.net.http.*;
import java.time.Instant;

public class Exercise20 {
    static class InterceptingHttpClient {
        private final HttpClient client;
        
        public InterceptingHttpClient() {
            this.client = HttpClient.newHttpClient();
        }
        
        public HttpResponse<String> send(HttpRequest request) throws Exception {
            // TODO: Log request
            
            // TODO: Add automatic headers
            HttpRequest modifiedRequest = HttpRequest.newBuilder(request, (name, value) -> true)
                .header("X-API-Key", "secret123")
                .header("X-Timestamp", String.valueOf(Instant.now().getEpochSecond()))
                .build();
            
            // TODO: Measure duration
            long start = System.currentTimeMillis();
            
            // TODO: Send request
            
            // TODO: Log response
            
            return null;
        }
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Use intercepting client
    }
}
