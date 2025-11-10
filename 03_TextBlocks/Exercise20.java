/**
 * Exercise 20: Regular Expression Patterns
 * Difficulty: Medium
 * 
 * Task: Create complex regex patterns using text blocks for readability.
 * 
 * Requirements:
 * 1. Create a regex pattern for email validation
 * 2. Use text block with comments for clarity
 * 3. Test the pattern against sample emails
 * 4. Use line continuation for long patterns
 * 
 * Expected Output:
 * Testing email: john.doe@example.com - Valid: true
 * Testing email: invalid.email - Valid: false
 * Testing email: user+tag@domain.co.uk - Valid: true
 */
public class Exercise20 {
    public static void main(String[] args) {
        // TODO: Create regex pattern using text block with line continuation
        // Pattern should validate email addresses
        String emailRegex = "";
        
        // Test cases
        String[] emails = {
            "john.doe@example.com",
            "invalid.email",
            "user+tag@domain.co.uk"
        };
        
        // TODO: Test each email against the pattern
        for (String email : emails) {
            boolean isValid = false; // Replace with actual validation
            System.out.println("Testing email: " + email + " - Valid: " + isValid);
        }
    }
}
