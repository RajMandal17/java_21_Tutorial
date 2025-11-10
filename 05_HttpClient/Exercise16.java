/**
 * Exercise 16: Request Retrying with Exponential Backoff
 * Difficulty: Medium
 * 
 * Task: Implement retry logic for failed requests.
 * 
 * Requirements:
 * 1. Attempt request up to 3 times
 * 2. Exponential backoff between retries (1s, 2s, 4s)
 * 3. Log each attempt
 * 4. Return response or throw exception after max retries
 * 
 * Expected Output:
 * Attempt 1: Failed (timeout)
 * Waiting 1 second...
 * Attempt 2: Failed (timeout)
 * Waiting 2 seconds...
 * Attempt 3: Success (200)
 */
import java.net.URI;
import java.net.http.*;
import java.time.Duration;

public class Exercise16 {
    public static void main(String[] args) throws Exception {
        // TODO: Implement retry logic
    }
    
    static HttpResponse<String> sendWithRetry(HttpClient client, HttpRequest request, int maxRetries) 
            throws Exception {
        // TODO: Implement retry with exponential backoff
        return null;
    }
}
