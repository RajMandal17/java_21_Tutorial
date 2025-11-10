/**
 * Exercise 16: Vehicle Type Hierarchy
 * Difficulty: Medium
 * 
 * Learn: Pattern matching with inheritance
 */
public class Exercise16 {
    
    static class Vehicle {
        String model;
        Vehicle(String model) { this.model = model; }
    }
    
    static class Car extends Vehicle {
        int doors;
        Car(String model, int doors) { 
            super(model); 
            this.doors = doors; 
        }
    }
    
    static class Bike extends Vehicle {
        boolean hasGear;
        Bike(String model, boolean hasGear) { 
            super(model); 
            this.hasGear = hasGear; 
        }
    }
    
    // TODO: Complete this method using pattern matching with instanceof
    // Car -> return model + " with " + doors + " doors"
    // Bike with gear -> return model + " (geared)"
    // Bike without gear -> return model + " (non-geared)"
    // Vehicle -> return "Unknown vehicle: " + model
    // Others -> return "Not a vehicle"
    public static String describeVehicle(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(describeVehicle(new Car("Sedan", 4)));       // Should print: Sedan with 4 doors
        System.out.println(describeVehicle(new Bike("Mountain", true))); // Should print: Mountain (geared)
        System.out.println(describeVehicle(new Bike("BMX", false)));    // Should print: BMX (non-geared)
    }
}
