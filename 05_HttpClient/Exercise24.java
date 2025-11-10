/**
 * Exercise 24: OAuth 2.0 Authentication Flow
 * Difficulty: Hard
 * 
 * Task: Implement OAuth 2.0 client credentials flow.
 * 
 * Requirements:
 * 1. Request access token from auth server
 * 2. Store and manage token
 * 3. Use token in API requests
 * 4. Handle token refresh
 * 5. Retry on 401 with new token
 * 
 * Expected Output:
 * Requesting access token...
 * Token received: eyJhbGc... (expires in 3600s)
 * Making API request with token...
 * API Response: 200 OK
 * Token expired, refreshing...
 * New token received
 * Retrying API request...
 * API Response: 200 OK
 */
import java.net.URI;
import java.net.http.*;
import java.time.Instant;
import java.util.Base64;

public class Exercise24 {
    static class OAuth2Client {
        private final HttpClient client;
        private final String tokenEndpoint;
        private final String clientId;
        private final String clientSecret;
        private String accessToken;
        private Instant tokenExpiry;
        
        public OAuth2Client(String tokenEndpoint, String clientId, String clientSecret) {
            this.client = HttpClient.newHttpClient();
            this.tokenEndpoint = tokenEndpoint;
            this.clientId = clientId;
            this.clientSecret = clientSecret;
        }
        
        public void authenticate() throws Exception {
            // TODO: Request token using client credentials
        }
        
        private void refreshToken() throws Exception {
            // TODO: Refresh access token
        }
        
        public HttpResponse<String> makeAuthenticatedRequest(String url) throws Exception {
            // TODO: Make request with Bearer token
            // TODO: Handle 401 and retry with new token
            return null;
        }
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Demonstrate OAuth flow
        // Note: Use mock/test OAuth server for practice
    }
}
