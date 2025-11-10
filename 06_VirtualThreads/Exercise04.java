/**
 * Exercise 4: Virtual Thread Executor
 * Difficulty: Easy
 * 
 * Task: Use Executors.newVirtualThreadPerTaskExecutor().
 * 
 * Requirements:
 * 1. Create virtual thread executor
 * 2. Submit multiple tasks
 * 3. Wait for all tasks to complete
 * 4. Properly close executor
 * 
 * Expected Output:
 * Submitting 5 tasks...
 * Task 1 running in: VirtualThread[#21]
 * Task 2 running in: VirtualThread[#22]
 * Task 3 running in: VirtualThread[#23]
 * Task 4 running in: VirtualThread[#24]
 * Task 5 running in: VirtualThread[#25]
 * All tasks completed
 */
import java.util.concurrent.*;

public class Exercise04 {
    public static void main(String[] args) {
        System.out.println("Submitting 5 tasks...");
        
        // TODO: Use try-with-resources to create virtual thread executor
        
        // TODO: Submit 5 tasks
        
        // TODO: Executor auto-closes and waits for completion
        
        System.out.println("All tasks completed");
    }
}
