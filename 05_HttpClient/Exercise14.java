/**
 * Exercise 14: Form Data Submission
 * Difficulty: Medium
 * 
 * Task: Submit form data (application/x-www-form-urlencoded).
 * 
 * Requirements:
 * 1. Create form data string
 * 2. Set proper Content-Type header
 * 3. POST to https://httpbin.org/post
 * 4. Verify data was sent correctly
 * 
 * Expected Output:
 * Form submitted successfully
 * Form data: name=John+Doe&email=john%40example.com&age=30
 */
import java.net.URI;
import java.net.http.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class Exercise14 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // TODO: Create form data
        String formData = "name=" + URLEncoder.encode("John Doe", StandardCharsets.UTF_8) +
                         "&email=" + URLEncoder.encode("john@example.com", StandardCharsets.UTF_8) +
                         "&age=30";
        
        // TODO: Build POST request with form data
        
        // TODO: Send and print response
    }
}
