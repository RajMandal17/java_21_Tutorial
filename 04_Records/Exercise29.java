/**
 * Exercise 29: Record-Based Command Pattern
 * Difficulty: Hard
 * 
 * Task: Implement command pattern with records for undo/redo functionality.
 * 
 * Requirements:
 * 1. Create sealed Command interface with record implementations
 * 2. Implement execute() and undo() for each command
 * 3. Create CommandHistory to track commands
 * 4. Support undo/redo operations
 * 
 * Expected Output:
 * Executing: CreateUser[name=Alice, email=alice@example.com]
 * User created: Alice
 * 
 * Executing: UpdateUser[id=1, newName=Alice Johnson]
 * User updated: Alice -> Alice Johnson
 * 
 * Executing: DeleteUser[id=1]
 * User deleted: Alice Johnson
 * 
 * Undoing...
 * User restored: Alice Johnson
 * 
 * Redoing...
 * User deleted: Alice Johnson
 */
import java.util.*;

public class Exercise29 {
    // TODO: Define sealed Command interface
    sealed interface Command permits CreateUser, UpdateUser, DeleteUser {
        void execute(UserStore store);
        void undo(UserStore store);
    }
    
    // TODO: Define command records
    
    // TODO: Define UserStore
    static class UserStore {
        private final Map<Integer, String> users = new HashMap<>();
        private int nextId = 1;
        
        // TODO: Implement store methods
    }
    
    // TODO: Implement CommandHistory
    static class CommandHistory {
        private final List<Command> history = new ArrayList<>();
        private int currentIndex = -1;
        
        public void execute(Command command, UserStore store) {
            // TODO: Execute and add to history
        }
        
        public void undo(UserStore store) {
            // TODO: Undo last command
        }
        
        public void redo(UserStore store) {
            // TODO: Redo next command
        }
    }
    
    public static void main(String[] args) {
        // TODO: Demonstrate command pattern with undo/redo
    }
}
