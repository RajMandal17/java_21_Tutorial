/**
 * Exercise 4: Handling Response Headers
 * Difficulty: Easy
 * 
 * Task: Access and display response headers.
 * 
 * Requirements:
 * 1. Make a GET request
 * 2. Access response headers
 * 3. Print important headers (Content-Type, Date, etc.)
 * 
 * Expected Output:
 * Content-Type: application/json; charset=utf-8
 * Date: Sun, 10 Nov 2025 ...
 * Server: cloudflare
 */
import java.net.URI;
import java.net.http.*;

public class Exercise04 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // TODO: Build request
        
        // TODO: Send request
        
        // TODO: Print response headers
        System.out.println("Response Headers:");
        // Hint: response.headers().map()
    }
}
