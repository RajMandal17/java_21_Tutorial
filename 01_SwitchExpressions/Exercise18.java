/**
 * Exercise 18: Parking Fee Calculator
 * Difficulty: Medium
 * 
 * Learn: Time-based calculations with switch
 */
public class Exercise18 {
    
    // TODO: Complete this method using switch expression with yield
    // Calculate parking fee based on vehicle type and hours:
    // Car: $2/hr for first 2 hours, then $3/hr
    // Bike: $1/hr for first 2 hours, then $1.5/hr
    // Truck: $5/hr for first 2 hours, then $7/hr
    public static double calculateParkingFee(String vehicleType, int hours) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(calculateParkingFee("Car", 1));    // Should print: 2.0
        System.out.println(calculateParkingFee("Car", 4));    // Should print: 10.0
        System.out.println(calculateParkingFee("Bike", 3));   // Should print: 3.5
        System.out.println(calculateParkingFee("Truck", 5));  // Should print: 31.0
    }
}
