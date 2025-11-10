/**
 * Exercise 13: Error Handling and Status Codes
 * Difficulty: Medium
 * 
 * Task: Handle different HTTP status codes appropriately.
 * 
 * Requirements:
 * 1. Make requests to URLs with different status codes
 * 2. Check status code before processing response
 * 3. Handle 2xx, 4xx, and 5xx responses differently
 * 4. Custom error messages
 * 
 * Expected Output:
 * Success (200): Got data successfully
 * Not Found (404): Resource not found
 * Server Error (500): Server encountered an error
 */
import java.net.URI;
import java.net.http.*;

public class Exercise13 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        String[] urls = {
            "https://httpbin.org/status/200",
            "https://httpbin.org/status/404",
            "https://httpbin.org/status/500"
        };
        
        for (String url : urls) {
            // TODO: Make request
            
            // TODO: Check status code and handle accordingly
            // 2xx: success
            // 4xx: client error
            // 5xx: server error
        }
    }
}
