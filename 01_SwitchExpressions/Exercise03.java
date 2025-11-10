/**
 * Exercise 03: Switch with Numbers
 * Difficulty: Easy
 * 
 * Learn: Use switch expression with integer values
 */
public class Exercise03 {
    
    // TODO: Complete this method using switch expression
    // Return the month name for numbers 1-12
    // Return "Invalid month" for other numbers
    public static String getMonthName(int month) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getMonthName(1));   // Should print: January
        System.out.println(getMonthName(6));   // Should print: June
        System.out.println(getMonthName(12));  // Should print: December
        System.out.println(getMonthName(13));  // Should print: Invalid month
    }
}
