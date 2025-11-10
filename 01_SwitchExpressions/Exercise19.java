/**
 * Exercise 19: Temperature Converter
 * Difficulty: Medium
 * 
 * Learn: Bidirectional conversion with switch
 */
public class Exercise19 {
    
    // TODO: Complete this method using switch expression with yield
    // Convert temperature between units:
    // "CtoF": Celsius to Fahrenheit: (C * 9/5) + 32
    // "FtoC": Fahrenheit to Celsius: (F - 32) * 5/9
    // "CtoK": Celsius to Kelvin: C + 273.15
    // "KtoC": Kelvin to Celsius: K - 273.15
    // Return converted value rounded to 2 decimal places
    public static double convertTemperature(double value, String conversion) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(convertTemperature(0, "CtoF"));     // Should print: 32.0
        System.out.println(convertTemperature(100, "CtoF"));   // Should print: 212.0
        System.out.println(convertTemperature(32, "FtoC"));    // Should print: 0.0
        System.out.println(convertTemperature(25, "CtoK"));    // Should print: 298.15
    }
}
