/**
 * Exercise 02: Multiple Case Labels
 * Difficulty: Easy
 * 
 * Learn: Use multiple case labels in a single case
 */
public class Exercise02 {
    
    // TODO: Complete this method using switch expression with multiple case labels
    // Return "Weekday" for Mon-Fri, "Weekend" for Sat-Sun
    public static String getDayType(String day) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getDayType("Monday"));    // Should print: Weekday
        System.out.println(getDayType("Wednesday")); // Should print: Weekday
        System.out.println(getDayType("Saturday"));  // Should print: Weekend
        System.out.println(getDayType("Sunday"));    // Should print: Weekend
    }
}
