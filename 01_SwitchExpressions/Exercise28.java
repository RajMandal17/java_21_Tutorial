/**
 * Exercise 28: Smart Thermostat Controller
 * Difficulty: Hard
 * 
 * Learn: IoT device logic with switch expressions
 */
public class Exercise28 {
    
    // TODO: Complete this method using switch expression with yield
    // Control thermostat based on mode, current temp, and target temp:
    // Mode "Heat": If current < target-2: "High heat", If current < target: "Low heat", else: "Off"
    // Mode "Cool": If current > target+2: "High cool", If current > target: "Low cool", else: "Off"
    // Mode "Auto": Use Heat logic if target > current, Cool logic if target < current
    // Mode "Off": Always return "Off"
    public static String controlThermostat(String mode, int currentTemp, int targetTemp) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(controlThermostat("Heat", 18, 22));   // Should print: High heat
        System.out.println(controlThermostat("Cool", 28, 24));   // Should print: High cool
        System.out.println(controlThermostat("Auto", 20, 22));   // Should print: Low heat
        System.out.println(controlThermostat("Off", 25, 22));    // Should print: Off
    }
}
