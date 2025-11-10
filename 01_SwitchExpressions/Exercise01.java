/**
 * Exercise 01: Basic Switch Expression
 * Difficulty: Easy
 * 
 * Learn: Convert a traditional switch statement to a switch expression
 */
public class Exercise01 {
    
    // TODO: Complete this method using switch expression
    // Return "Morning" for hours 6-11, "Afternoon" for 12-17, 
    // "Evening" for 18-21, "Night" for 22-5
    public static String getTimeOfDay(int hour) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getTimeOfDay(8));   // Should print: Morning
        System.out.println(getTimeOfDay(14));  // Should print: Afternoon
        System.out.println(getTimeOfDay(20));  // Should print: Evening
        System.out.println(getTimeOfDay(23));  // Should print: Night
        System.out.println(getTimeOfDay(3));   // Should print: Night
    }
}
