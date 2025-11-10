/**
 * Exercise 22: HTTP/2 Server Push Handling
 * Difficulty: Hard
 * 
 * Task: Handle HTTP/2 server push (when available).
 * 
 * Requirements:
 * 1. Configure client for HTTP/2
 * 2. Implement PushPromiseHandler
 * 3. Accept or reject push promises
 * 4. Process pushed resources
 * 
 * Expected Output:
 * Main request: index.html
 * Push promise received: style.css (accepted)
 * Push promise received: script.js (accepted)
 * Pushed resource loaded: style.css (15KB)
 * Pushed resource loaded: script.js (8KB)
 */
import java.net.URI;
import java.net.http.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class Exercise22 {
    public static void main(String[] args) throws Exception {
        // TODO: Create HTTP/2 client
        
        // TODO: Implement PushPromiseHandler
        HttpResponse.PushPromiseHandler<String> pushHandler = 
            (initial, pushPromise, acceptor) -> {
                // TODO: Handle push promise
                return null;
            };
        
        // TODO: Make request with push handler
        
        // TODO: Process main and pushed responses
    }
}
