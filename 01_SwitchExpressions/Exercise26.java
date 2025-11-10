/**
 * Exercise 26: Data Validation Engine
 * Difficulty: Hard
 * 
 * Learn: Validation logic with switch expressions
 */
public class Exercise26 {
    
    // TODO: Complete this method using switch expression with yield
    // Validate input based on data type and return error message or "Valid":
    // "email": Check if contains @ and . -> "Valid" or "Invalid email format"
    // "phone": Check if 10 digits -> "Valid" or "Invalid phone number"
    // "zip": Check if 5 or 6 digits -> "Valid" or "Invalid zip code"
    // "age": Check if number between 0-120 -> "Valid" or "Invalid age"
    // Others: "Unknown validation type"
    public static String validateInput(String type, String value) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(validateInput("email", "test@example.com"));  // Should print: Valid
        System.out.println(validateInput("email", "invalid"));           // Should print: Invalid email format
        System.out.println(validateInput("phone", "1234567890"));        // Should print: Valid
        System.out.println(validateInput("age", "25"));                  // Should print: Valid
    }
}
