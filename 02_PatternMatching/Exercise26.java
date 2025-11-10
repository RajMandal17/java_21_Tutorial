/**
 * Exercise 26: State Machine with Pattern Matching
 * Difficulty: Hard
 * 
 * Learn: Implement state transitions with pattern matching
 */
public class Exercise26 {
    
    sealed interface State permits Idle, Running, Paused, Stopped {}
    record Idle() implements State {}
    record Running(int progress) implements State {}
    record Paused(int progress) implements State {}
    record Stopped(String reason) implements State {}
    
    sealed interface Event permits Start, Pause, Resume, Stop, Update {}
    record Start() implements Event {}
    record Pause() implements Event {}
    record Resume() implements Event {}
    record Stop(String reason) implements Event {}
    record Update(int delta) implements Event {}
    
    // TODO: Complete this method using pattern matching
    // Implement state transitions:
    // Idle + Start -> Running(0)
    // Running + Pause -> Paused(progress)
    // Running + Update -> Running(progress + delta)
    // Running + Stop -> Stopped(reason)
    // Paused + Resume -> Running(progress)
    // Paused + Stop -> Stopped(reason)
    // Any other combination -> return current state
    public static State transition(State currentState, Event event) {
        // Write your code here
        return currentState;
    }
    
    public static void main(String[] args) {
        // Test cases
        State s1 = transition(new Idle(), new Start());
        System.out.println(s1);  // Should print: Running[progress=0]
        
        State s2 = transition(s1, new Update(50));
        System.out.println(s2);  // Should print: Running[progress=50]
        
        State s3 = transition(s2, new Pause());
        System.out.println(s3);  // Should print: Paused[progress=50]
        
        State s4 = transition(s3, new Resume());
        System.out.println(s4);  // Should print: Running[progress=50]
    }
}
