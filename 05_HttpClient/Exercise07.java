/**
 * Exercise 7: Request Timeout
 * Difficulty: Easy
 * 
 * Task: Set timeout for HTTP requests.
 * 
 * Requirements:
 * 1. Configure client with timeout
 * 2. Set request timeout
 * 3. Handle timeout exception
 * 
 * Expected Output:
 * Request successful within timeout
 * OR
 * Request timed out after 5 seconds
 */
import java.net.URI;
import java.net.http.*;
import java.time.Duration;

public class Exercise07 {
    public static void main(String[] args) {
        // TODO: Create HttpClient with timeout
        
        // TODO: Build request with timeout
        
        try {
            // TODO: Send request
            System.out.println("Request successful within timeout");
        } catch (Exception e) {
            System.out.println("Request timed out: " + e.getMessage());
        }
    }
}
