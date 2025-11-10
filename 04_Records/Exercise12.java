/**
 * Exercise 12: Record Pattern Matching with instanceof
 * Difficulty: Medium
 * 
 * Task: Use pattern matching to deconstruct records.
 * 
 * Requirements:
 * 1. Create Shape sealed interface
 * 2. Create Rectangle and Circle records implementing Shape
 * 3. Use pattern matching to extract fields
 * 4. Calculate area based on shape type
 * 
 * Expected Output:
 * Rectangle area: 50.0
 * Circle area: 78.53981633974483
 */
public class Exercise12 {
    // TODO: Define sealed Shape interface
    sealed interface Shape permits Rectangle, Circle {}
    
    // TODO: Define Rectangle record
    
    // TODO: Define Circle record
    
    public static double calculateArea(Shape shape) {
        // TODO: Use pattern matching with instanceof
        return 0.0;
    }
    
    public static void main(String[] args) {
        // TODO: Create shapes and calculate areas
    }
}
