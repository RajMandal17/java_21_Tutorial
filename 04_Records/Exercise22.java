/**
 * Exercise 22: Record-Based State Machine
 * Difficulty: Hard
 * 
 * Task: Implement a state machine using records.
 * 
 * Requirements:
 * 1. Create sealed State interface with record implementations
 * 2. Implement state transitions
 * 3. Process events and change states
 * 4. Track state history
 * 
 * Expected Output:
 * Initial: Idle
 * Processing event START -> Running[taskId=123]
 * Processing event PAUSE -> Paused[taskId=123, reason=User requested]
 * Processing event RESUME -> Running[taskId=123]
 * Processing event COMPLETE -> Completed[taskId=123, result=Success]
 */
public class Exercise22 {
    // TODO: Define sealed State interface
    sealed interface State permits Idle, Running, Paused, Completed, Failed {}
    
    // TODO: Define state records
    
    // TODO: Define Event enum
    enum Event { START, PAUSE, RESUME, COMPLETE, FAIL }
    
    // TODO: Implement state machine logic
    static class StateMachine {
        private State currentState;
        
        public StateMachine() {
            // TODO: Initialize
        }
        
        public State transition(Event event, Object... params) {
            // TODO: Implement state transitions
            return currentState;
        }
    }
    
    public static void main(String[] args) {
        // TODO: Create state machine and process events
    }
}
