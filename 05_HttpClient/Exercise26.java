/**
 * Exercise 26: Connection Pool Configuration
 * Difficulty: Hard
 * 
 * Task: Configure and monitor HTTP connection pool.
 * 
 * Requirements:
 * 1. Create custom Executor for connection pool
 * 2. Configure connection limits
 * 3. Monitor active connections
 * 4. Implement connection timeout and keep-alive
 * 5. Test with high concurrency
 * 
 * Expected Output:
 * Connection pool: max=10, timeout=30s
 * Active connections: 0/10
 * Sending 50 concurrent requests...
 * Active connections: 10/10 (pool saturated)
 * Request queued: waiting for available connection
 * Active connections: 8/10
 * ...
 * All requests completed
 * Final pool stats: 50 requests, 10 connections reused
 */
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Exercise26 {
    static class PooledHttpClient {
        private final HttpClient client;
        private final ExecutorService executor;
        private final AtomicInteger activeConnections;
        private final int maxConnections;
        
        public PooledHttpClient(int maxConnections) {
            this.maxConnections = maxConnections;
            this.activeConnections = new AtomicInteger(0);
            
            // TODO: Configure custom executor
            this.executor = Executors.newFixedThreadPool(maxConnections);
            
            // TODO: Build client with custom executor and settings
            this.client = HttpClient.newBuilder()
                .executor(executor)
                .connectTimeout(Duration.ofSeconds(30))
                .build();
        }
        
        public CompletableFuture<HttpResponse<String>> sendAsync(HttpRequest request) {
            // TODO: Track active connections
            activeConnections.incrementAndGet();
            
            return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .whenComplete((response, error) -> {
                    activeConnections.decrementAndGet();
                    System.out.println("Active connections: " + 
                        activeConnections.get() + "/" + maxConnections);
                });
        }
        
        public void shutdown() {
            executor.shutdown();
        }
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Test with high concurrency
    }
}
