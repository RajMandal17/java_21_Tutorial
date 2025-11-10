/**
 * Exercise 18: Response Body Processing - Different Formats
 * Difficulty: Medium
 * 
 * Task: Handle different response body types.
 * 
 * Requirements:
 * 1. Handle String response
 * 2. Handle byte array response
 * 3. Handle response as Stream
 * 4. Save response to file
 * 
 * Expected Output:
 * String response: 150 chars
 * Byte array response: 150 bytes
 * Stream processing: complete
 * Saved to file: response.txt
 */
import java.net.URI;
import java.net.http.*;
import java.nio.file.*;

public class Exercise18 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String url = "https://jsonplaceholder.typicode.com/posts/1";
        
        // TODO: Handle as String
        
        // TODO: Handle as byte array
        
        // TODO: Handle as Stream
        
        // TODO: Save to file
    }
}
