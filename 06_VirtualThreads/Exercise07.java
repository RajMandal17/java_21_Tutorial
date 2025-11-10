/**
 * Exercise 7: Exception Handling in Virtual Threads
 * Difficulty: Easy
 * 
 * Task: Handle exceptions in virtual threads properly.
 * 
 * Requirements:
 * 1. Create virtual threads that may throw exceptions
 * 2. Set uncaught exception handler
 * 3. Handle exceptions gracefully
 * 4. Continue execution
 * 
 * Expected Output:
 * Starting 5 tasks (some will fail)...
 * Task 1: Success
 * Task 2: Failed - Exception in task 2
 * Task 3: Success
 * Task 4: Failed - Exception in task 4
 * Task 5: Success
 * Completed with 2 failures
 */
import java.util.concurrent.atomic.AtomicInteger;

public class Exercise07 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Starting 5 tasks (some will fail)...");
        
        AtomicInteger failures = new AtomicInteger(0);
        
        // TODO: Create virtual threads with exception handler
        
        // TODO: Some tasks succeed, some throw exceptions
        
        System.out.println("Completed with " + failures.get() + " failures");
    }
}
