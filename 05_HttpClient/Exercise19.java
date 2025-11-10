/**
 * Exercise 19: Custom Response Body Handler
 * Difficulty: Medium
 * 
 * Task: Create a custom BodyHandler for specialized processing.
 * 
 * Requirements:
 * 1. Implement custom BodyHandler
 * 2. Process response line by line
 * 3. Filter and transform data
 * 4. Return custom result object
 * 
 * Expected Output:
 * Lines processed: 15
 * JSON fields found: 4
 * Content size: 292 bytes
 */
import java.net.URI;
import java.net.http.*;
import java.nio.charset.StandardCharsets;

public class Exercise19 {
    record ProcessedResponse(int lineCount, int fieldCount, int size) {}
    
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // TODO: Create request
        
        // TODO: Use custom body handler
        // Hint: BodyHandlers.fromLineSubscriber()
        
        // TODO: Process and print results
    }
}
