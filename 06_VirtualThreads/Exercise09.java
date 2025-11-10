/**
 * Exercise 9: Virtual Threads with Sleep
 * Difficulty: Easy
 * 
 * Task: Demonstrate that blocking operations are cheap in virtual threads.
 * 
 * Requirements:
 * 1. Create many virtual threads that sleep
 * 2. Show they don't block each other
 * 3. Complete faster than sequential execution
 * 4. Compare with platform threads (if possible)
 * 
 * Expected Output:
 * Sequential execution (5 tasks × 1s each): ~5000ms
 * 
 * Virtual threads (5 tasks × 1s each concurrently): ~1050ms
 * Speedup: 4.8x
 */
import java.util.concurrent.*;

public class Exercise09 {
    public static void main(String[] args) throws Exception {
        int taskCount = 5;
        int sleepTime = 1000; // ms
        
        // TODO: Sequential execution
        long seqStart = System.currentTimeMillis();
        for (int i = 0; i < taskCount; i++) {
            Thread.sleep(sleepTime);
        }
        long seqDuration = System.currentTimeMillis() - seqStart;
        
        System.out.println("Sequential execution (" + taskCount + " tasks × " + 
            sleepTime + "ms each): ~" + seqDuration + "ms\n");
        
        // TODO: Virtual threads concurrent execution
        
        // TODO: Calculate speedup
    }
}
