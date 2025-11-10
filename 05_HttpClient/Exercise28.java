/**
 * Exercise 28: Circuit Breaker Pattern
 * Difficulty: Hard
 * 
 * Task: Implement circuit breaker for resilient HTTP clients.
 * 
 * Requirements:
 * 1. Track failure rate
 * 2. Open circuit after threshold failures
 * 3. Half-open state for testing recovery
 * 4. Close circuit when service recovers
 * 5. Fallback responses when circuit is open
 * 
 * Expected Output:
 * Request 1: Success (200)
 * Request 2: Success (200)
 * Request 3: Failed (timeout)
 * Request 4: Failed (timeout)
 * Request 5: Failed (timeout)
 * Circuit OPENED - failure threshold exceeded (3/5)
 * Request 6: REJECTED - circuit is open
 * Request 7: REJECTED - circuit is open
 * Waiting for circuit reset...
 * Circuit HALF-OPEN - testing service
 * Request 8: Success (200)
 * Circuit CLOSED - service recovered
 */
import java.net.URI;
import java.net.http.*;
import java.time.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Exercise28 {
    enum CircuitState { CLOSED, OPEN, HALF_OPEN }
    
    static class CircuitBreaker {
        private final HttpClient client;
        private final int failureThreshold;
        private final Duration timeout;
        private final Duration resetTimeout;
        
        private CircuitState state = CircuitState.CLOSED;
        private final AtomicInteger failureCount = new AtomicInteger(0);
        private final AtomicInteger successCount = new AtomicInteger(0);
        private Instant lastFailureTime;
        
        public CircuitBreaker(int failureThreshold, Duration timeout, Duration resetTimeout) {
            this.client = HttpClient.newBuilder()
                .connectTimeout(timeout)
                .build();
            this.failureThreshold = failureThreshold;
            this.timeout = timeout;
            this.resetTimeout = resetTimeout;
        }
        
        public HttpResponse<String> send(HttpRequest request) throws Exception {
            // TODO: Check circuit state
            
            // TODO: If OPEN, check if reset timeout passed
            
            // TODO: If HALF_OPEN, allow single test request
            
            // TODO: If CLOSED, send normally
            
            // TODO: Track success/failure and update state
            
            return null;
        }
        
        private void onSuccess() {
            // TODO: Reset failure count, close circuit if half-open
        }
        
        private void onFailure() {
            // TODO: Increment failure count, open circuit if threshold exceeded
        }
        
        private boolean shouldAttemptReset() {
            // TODO: Check if enough time passed to try half-open
            return false;
        }
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Simulate failures and recovery
    }
}
