/**
 * Exercise 10: Reusable HttpClient
 * Difficulty: Easy
 * 
 * Task: Demonstrate client reusability and connection pooling.
 * 
 * Requirements:
 * 1. Create single HttpClient instance
 * 2. Make multiple requests with same client
 * 3. Measure time to show connection reuse benefit
 * 
 * Expected Output:
 * Request 1: 200 (250ms)
 * Request 2: 200 (120ms) - faster due to connection reuse
 * Request 3: 200 (115ms)
 * Total time: 485ms
 */
import java.net.URI;
import java.net.http.*;

public class Exercise10 {
    public static void main(String[] args) throws Exception {
        // TODO: Create single HttpClient
        
        long startTime = System.currentTimeMillis();
        
        // TODO: Make multiple requests
        String[] urls = {
            "https://jsonplaceholder.typicode.com/posts/1",
            "https://jsonplaceholder.typicode.com/posts/2",
            "https://jsonplaceholder.typicode.com/posts/3"
        };
        
        for (String url : urls) {
            // TODO: Send request and measure time
        }
        
        long totalTime = System.currentTimeMillis() - startTime;
        System.out.println("Total time: " + totalTime + "ms");
    }
}
