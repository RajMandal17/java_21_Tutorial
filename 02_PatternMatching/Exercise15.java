/**
 * Exercise 15: Shape Area Calculator
 * Difficulty: Medium
 * 
 * Learn: Pattern matching with sealed class hierarchy
 */
public class Exercise15 {
    
    sealed interface Shape permits Circle, Rectangle, Triangle {}
    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}
    
    // TODO: Complete this method using pattern matching with records
    // Circle -> return π * r²
    // Rectangle -> return width * height
    // Triangle -> return (base * height) / 2
    public static double calculateArea(Shape shape) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(calculateArea(new Circle(5)));              // Should print: ~78.54
        System.out.println(calculateArea(new Rectangle(4, 6)));        // Should print: 24.0
        System.out.println(calculateArea(new Triangle(8, 5)));         // Should print: 20.0
    }
}
