/**
 * Exercise 16: Record Pattern in Switch
 * Difficulty: Medium
 * 
 * Task: Use record patterns in switch expressions (Java 21 feature).
 * 
 * Requirements:
 * 1. Create different message types as records
 * 2. Use switch with record patterns
 * 3. Extract fields directly in switch
 * 4. Process different message types
 * 
 * Expected Output:
 * Text message from Alice: Hello!
 * Image from Bob: vacation.jpg (2048 KB)
 * Video from Carol: birthday.mp4 (3:45)
 */
public class Exercise16 {
    // TODO: Define sealed Message interface
    sealed interface Message permits TextMessage, ImageMessage, VideoMessage {}
    
    // TODO: Define message record types
    
    public static String processMessage(Message msg) {
        // TODO: Use switch with record patterns
        return switch (msg) {
            // TODO: Handle each message type
            default -> "Unknown message";
        };
    }
    
    public static void main(String[] args) {
        // TODO: Create different messages and process them
    }
}
