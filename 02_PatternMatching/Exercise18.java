/**
 * Exercise 18: Point Distance Calculator
 * Difficulty: Medium
 * 
 * Learn: Record pattern with calculations
 */
public class Exercise18 {
    
    record Point(int x, int y) {}
    record Point3D(int x, int y, int z) {}
    
    // TODO: Complete this method using pattern matching with records
    // Point -> calculate distance from origin: sqrt(x² + y²)
    // Point3D -> calculate distance from origin: sqrt(x² + y² + z²)
    // Others -> return -1.0
    public static double distanceFromOrigin(Object obj) {
        // Write your code here
        return -1.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(distanceFromOrigin(new Point(3, 4)));        // Should print: 5.0
        System.out.println(distanceFromOrigin(new Point(5, 12)));       // Should print: 13.0
        System.out.println(distanceFromOrigin(new Point3D(2, 2, 1)));   // Should print: 3.0
    }
}
