/**
 * Exercise 15: File Upload Simulation
 * Difficulty: Medium
 * 
 * Task: Upload file content using multipart/form-data concept.
 * 
 * Requirements:
 * 1. Read file content (or simulate with string)
 * 2. Create multipart boundary
 * 3. Build multipart request body
 * 4. Send to server
 * 
 * Expected Output:
 * File uploaded successfully
 * Size: 256 bytes
 * Content-Type: text/plain
 */
import java.net.URI;
import java.net.http.*;

public class Exercise15 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // TODO: Simulate file content
        String fileContent = "This is the file content for upload test.";
        String boundary = "----WebKitFormBoundary7MA4YWxkTrZu0gW";
        
        // TODO: Build multipart body
        String multipartBody = "--" + boundary + "\r\n" +
            "Content-Disposition: form-data; name=\"file\"; filename=\"test.txt\"\r\n" +
            "Content-Type: text/plain\r\n\r\n" +
            fileContent + "\r\n" +
            "--" + boundary + "--\r\n";
        
        // TODO: Build and send POST request
        
        // TODO: Print response
    }
}
