/**
 * Exercise 27: Flight Booking Pricing
 * Difficulty: Hard
 * 
 * Learn: Complex pricing logic with multiple variables
 */
public class Exercise27 {
    
    // TODO: Complete this method using switch expression with yield
    // Calculate flight price based on class, season, and days before departure:
    // Base prices - Economy: $200, Business: $500, First: $1000
    // Season multiplier - Peak: 1.5x, Regular: 1.0x, Off: 0.7x
    // Early bird discount - >30 days: 10% off, 15-30 days: 5% off, <15 days: no discount
    // Apply season multiplier first, then discount
    public static double calculateFlightPrice(String flightClass, String season, int daysBeforeDeparture) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(calculateFlightPrice("Economy", "Peak", 45));     // Should print: 270.0
        System.out.println(calculateFlightPrice("Business", "Regular", 20)); // Should print: 475.0
        System.out.println(calculateFlightPrice("First", "Off", 10));        // Should print: 700.0
    }
}
