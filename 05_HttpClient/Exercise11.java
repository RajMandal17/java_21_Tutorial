/**
 * Exercise 11: Asynchronous Requests
 * Difficulty: Medium
 * 
 * Task: Make async requests using CompletableFuture.
 * 
 * Requirements:
 * 1. Send multiple async requests
 * 2. Use CompletableFuture.allOf() to wait for all
 * 3. Process results when available
 * 4. Handle exceptions
 * 
 * Expected Output:
 * Sent 3 async requests...
 * Response 1: 200
 * Response 2: 200
 * Response 3: 200
 * All requests completed in: 350ms
 */
import java.net.URI;
import java.net.http.*;
import java.util.concurrent.CompletableFuture;

public class Exercise11 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // TODO: Create async requests
        String[] urls = {
            "https://jsonplaceholder.typicode.com/posts/1",
            "https://jsonplaceholder.typicode.com/posts/2",
            "https://jsonplaceholder.typicode.com/posts/3"
        };
        
        long start = System.currentTimeMillis();
        
        // TODO: Send async requests and collect CompletableFutures
        
        // TODO: Wait for all to complete using CompletableFuture.allOf()
        
        // TODO: Print results
        
        System.out.println("All requests completed in: " + 
            (System.currentTimeMillis() - start) + "ms");
    }
}
