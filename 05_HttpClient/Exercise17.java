/**
 * Exercise 17: Concurrent Requests with Rate Limiting
 * Difficulty: Medium
 * 
 * Task: Make multiple concurrent requests with rate limiting.
 * 
 * Requirements:
 * 1. Send 10 requests concurrently
 * 2. Limit to max 3 concurrent requests
 * 3. Use Semaphore for rate limiting
 * 4. Track completion time
 * 
 * Expected Output:
 * Starting 10 requests (max 3 concurrent)...
 * Completed request 1
 * Completed request 2
 * Completed request 3
 * ...
 * All requests completed in: 1250ms
 */
import java.net.URI;
import java.net.http.*;
import java.util.concurrent.*;

public class Exercise17 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        Semaphore semaphore = new Semaphore(3); // Max 3 concurrent
        
        // TODO: Create 10 async requests with semaphore limiting
        
        // TODO: Track completion
    }
}
