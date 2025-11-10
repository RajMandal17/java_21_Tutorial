/**
 * Exercise 15: BMI Category Calculator
 * Difficulty: Medium
 * 
 * Learn: Handle ranges and calculations together
 */
public class Exercise15 {
    
    // TODO: Complete this method using switch expression
    // Calculate BMI = weight / (height * height)
    // Then return category based on BMI:
    // <18.5: Underweight, 18.5-24.9: Normal, 25-29.9: Overweight, >=30: Obese
    // Hint: Convert BMI to int and use ranges
    public static String getBMICategory(double weightKg, double heightM) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getBMICategory(50, 1.7));   // Should print: Underweight
        System.out.println(getBMICategory(70, 1.75));  // Should print: Normal
        System.out.println(getBMICategory(85, 1.75));  // Should print: Overweight
        System.out.println(getBMICategory(100, 1.75)); // Should print: Obese
    }
}
