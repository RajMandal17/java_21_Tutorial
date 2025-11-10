/**
 * Exercise 5: Massive Concurrency with Virtual Threads
 * Difficulty: Easy
 * 
 * Task: Create thousands of virtual threads easily.
 * 
 * Requirements:
 * 1. Create 10,000 virtual threads
 * 2. Each thread simulates work with sleep
 * 3. Measure total execution time
 * 4. All complete successfully
 * 
 * Expected Output:
 * Creating 10,000 virtual threads...
 * Thread 0 working...
 * Thread 1 working...
 * ...
 * Thread 9999 working...
 * All 10,000 threads completed in: 1250ms
 */
import java.util.concurrent.*;
import java.util.stream.*;

public class Exercise05 {
    public static void main(String[] args) throws Exception {
        int threadCount = 10_000;
        System.out.println("Creating " + threadCount + " virtual threads...");
        
        long start = System.currentTimeMillis();
        
        // TODO: Create 10,000 virtual threads using executor
        
        // TODO: Each thread sleeps for 100ms
        
        long duration = System.currentTimeMillis() - start;
        System.out.println("All " + threadCount + " threads completed in: " + duration + "ms");
    }
}
