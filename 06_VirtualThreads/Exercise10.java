/**
 * Exercise 10: ThreadLocal with Virtual Threads
 * Difficulty: Easy
 * 
 * Task: Use ThreadLocal variables with virtual threads.
 * 
 * Requirements:
 * 1. Create ThreadLocal variable
 * 2. Each virtual thread sets its own value
 * 3. Verify values don't interfere
 * 4. Understand ThreadLocal behavior
 * 
 * Expected Output:
 * Thread worker-1: My value is 1
 * Thread worker-2: My value is 2
 * Thread worker-3: My value is 3
 * Thread worker-1: Still my value: 1
 * Thread worker-2: Still my value: 2
 * Thread worker-3: Still my value: 3
 * 
 * Note: ThreadLocal works with virtual threads but consider alternatives for better scalability
 */
public class Exercise10 {
    private static final ThreadLocal<Integer> threadLocal = new ThreadLocal<>();
    
    public static void main(String[] args) throws InterruptedException {
        // TODO: Create 3 virtual threads
        
        // TODO: Each sets its own ThreadLocal value
        
        // TODO: Each reads and verifies its value later
        
        // TODO: Wait for all threads
    }
}
