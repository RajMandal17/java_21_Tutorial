/**
 * Exercise 25: Request/Response Caching System
 * Difficulty: Hard
 * 
 * Task: Implement HTTP caching with ETags and Last-Modified.
 * 
 * Requirements:
 * 1. Cache responses with expiration
 * 2. Use ETags for validation
 * 3. Handle 304 Not Modified responses
 * 4. Implement cache eviction policy (LRU)
 * 
 * Expected Output:
 * Request 1: CACHE MISS - Fetching from server (200)
 * Cached with ETag: "abc123"
 * 
 * Request 2: CACHE HIT - Using cached response
 * 
 * Request 3: CACHE EXPIRED - Validating with If-None-Match
 * Response: 304 Not Modified - Cache still valid
 * 
 * Request 4: CACHE EXPIRED - Validating with If-None-Match
 * Response: 200 OK - Content changed, updating cache
 */
import java.net.URI;
import java.net.http.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Exercise25 {
    record CachedResponse(String body, String etag, Instant expiry, int statusCode) {}
    
    static class HttpCache {
        private final Map<String, CachedResponse> cache = new ConcurrentHashMap<>();
        private final HttpClient client = HttpClient.newHttpClient();
        private final Duration defaultCacheDuration = Duration.ofMinutes(5);
        
        public HttpResponse<String> get(String url) throws Exception {
            // TODO: Check cache first
            
            // TODO: If cached and not expired, return cached
            
            // TODO: If expired, validate with ETag
            
            // TODO: If miss, fetch and cache
            
            return null;
        }
        
        private HttpResponse<String> fetchWithValidation(String url, String etag) throws Exception {
            // TODO: Add If-None-Match header
            return null;
        }
        
        private void cacheResponse(String url, HttpResponse<String> response) {
            // TODO: Extract ETag and cache
        }
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Demonstrate caching behavior
    }
}
