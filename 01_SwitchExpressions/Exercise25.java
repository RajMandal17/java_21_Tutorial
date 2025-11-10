/**
 * Exercise 25: Nested Switch Expressions
 * Difficulty: Hard
 * 
 * Learn: Use switch inside switch for complex scenarios
 */
public class Exercise25 {
    
    // TODO: Complete this method using nested switch expressions
    // Calculate ride fare based on vehicle type and time of day:
    // Car: Morning(6-10): $10, Day(10-18): $8, Evening(18-22): $12, Night(22-6): $15
    // Bike: Morning: $5, Day: $4, Evening: $6, Night: $8
    // Auto: Morning: $7, Day: $6, Evening: $9, Night: $11
    public static double calculateRideFare(String vehicle, int hour) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(calculateRideFare("Car", 8));    // Should print: 10.0
        System.out.println(calculateRideFare("Bike", 15));  // Should print: 4.0
        System.out.println(calculateRideFare("Auto", 20));  // Should print: 9.0
        System.out.println(calculateRideFare("Car", 23));   // Should print: 15.0
    }
}
