/**
 * Exercise 3: POST Request with JSON Body
 * Difficulty: Easy
 * 
 * Task: Send a POST request with JSON data.
 * 
 * Requirements:
 * 1. Create JSON string for request body
 * 2. Build POST request to https://jsonplaceholder.typicode.com/posts
 * 3. Set Content-Type header
 * 4. Print response
 * 
 * Expected Output:
 * Status Code: 201
 * Created Post ID: 101
 */
import java.net.URI;
import java.net.http.*;

public class Exercise03 {
    public static void main(String[] args) throws Exception {
        // TODO: Create JSON body
        String json = """
            {
                "title": "My Post",
                "body": "This is the content",
                "userId": 1
            }
            """;
        
        // TODO: Create HttpClient
        
        // TODO: Build POST request with body and headers
        
        // TODO: Send and print response
    }
}
