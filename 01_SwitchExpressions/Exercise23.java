/**
 * Exercise 23: Smart Recommendation Engine
 * Difficulty: Hard
 * 
 * Learn: Complex decision logic with multiple factors
 */
public class Exercise23 {
    
    // TODO: Complete this method using switch expression with yield
    // Recommend activity based on weather and temperature:
    // Sunny & Hot (>30°C): "Beach or Pool"
    // Sunny & Warm (20-30°C): "Outdoor Sports"
    // Sunny & Cool (<20°C): "Hiking"
    // Rainy & Warm (>15°C): "Indoor Gaming"
    // Rainy & Cold (<=15°C): "Movie Marathon"
    // Cloudy: "Shopping"
    // Snowy: "Skiing"
    public static String recommendActivity(String weather, int temperature) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(recommendActivity("Sunny", 35));   // Should print: Beach or Pool
        System.out.println(recommendActivity("Sunny", 25));   // Should print: Outdoor Sports
        System.out.println(recommendActivity("Rainy", 20));   // Should print: Indoor Gaming
        System.out.println(recommendActivity("Snowy", 0));    // Should print: Skiing
    }
}
