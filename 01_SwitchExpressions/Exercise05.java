/**
 * Exercise 05: Enum with Switch Expression
 * Difficulty: Easy
 * 
 * Learn: Use enums with switch expressions
 */
public class Exercise05 {
    
    enum TrafficLight {
        RED, YELLOW, GREEN
    }
    
    // TODO: Complete this method using switch expression
    // RED -> "Stop", YELLOW -> "Slow down", GREEN -> "Go"
    public static String getAction(TrafficLight light) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getAction(TrafficLight.RED));     // Should print: Stop
        System.out.println(getAction(TrafficLight.YELLOW));  // Should print: Slow down
        System.out.println(getAction(TrafficLight.GREEN));   // Should print: Go
    }
}
