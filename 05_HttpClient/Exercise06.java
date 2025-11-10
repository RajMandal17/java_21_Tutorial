/**
 * Exercise 6: PUT and DELETE Requests
 * Difficulty: Easy
 * 
 * Task: Implement PUT and DELETE methods.
 * 
 * Requirements:
 * 1. Send PUT request to update a resource
 * 2. Send DELETE request to remove a resource
 * 3. Print responses for both
 * 
 * Expected Output:
 * PUT Response: 200 - Resource updated
 * DELETE Response: 200 - Resource deleted
 */
import java.net.URI;
import java.net.http.*;

public class Exercise06 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // TODO: Build and send PUT request
        String updateJson = """
            {
                "title": "Updated Title",
                "body": "Updated Content",
                "userId": 1
            }
            """;
        
        // TODO: Build and send DELETE request
        
        System.out.println("PUT Response: " + /* status */);
        System.out.println("DELETE Response: " + /* status */);
    }
}
