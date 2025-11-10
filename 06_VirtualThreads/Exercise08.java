/**
 * Exercise 8: Virtual Threads with Shared State
 * Difficulty: Easy
 * 
 * Task: Safely share state between virtual threads.
 * 
 * Requirements:
 * 1. Create shared counter
 * 2. Multiple virtual threads increment it
 * 3. Use proper synchronization
 * 4. Verify final count is correct
 * 
 * Expected Output:
 * Starting 1000 threads to increment counter...
 * Thread 1: Counter = 1
 * Thread 2: Counter = 2
 * ...
 * Final counter value: 1000
 * Expected: 1000
 * Test PASSED
 */
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Exercise08 {
    public static void main(String[] args) throws Exception {
        int threadCount = 1000;
        AtomicInteger counter = new AtomicInteger(0);
        
        System.out.println("Starting " + threadCount + " threads to increment counter...");
        
        // TODO: Create virtual threads that increment counter
        
        // TODO: Wait for all to complete
        
        System.out.println("Final counter value: " + counter.get());
        System.out.println("Expected: " + threadCount);
        System.out.println("Test " + (counter.get() == threadCount ? "PASSED" : "FAILED"));
    }
}
