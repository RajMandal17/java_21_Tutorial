/**
 * Exercise 5: Setting Request Headers
 * Difficulty: Easy
 * 
 * Task: Add custom headers to a request.
 * 
 * Requirements:
 * 1. Build request with custom headers
 * 2. Add User-Agent, Accept, and custom header
 * 3. Send to https://httpbin.org/headers (echoes headers back)
 * 4. Verify headers were sent
 * 
 * Expected Output:
 * Headers sent:
 * User-Agent: MyJavaApp/1.0
 * Accept: application/json
 * X-Custom-Header: MyValue
 */
import java.net.URI;
import java.net.http.*;

public class Exercise05 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // TODO: Build request with multiple headers
        
        // TODO: Send and print response
    }
}
