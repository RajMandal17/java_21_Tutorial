/**
 * Exercise 13: HTTP Status Code Handler
 * Difficulty: Medium
 * 
 * Learn: Handle real-world scenarios with switch expressions
 */
public class Exercise13 {
    
    // TODO: Complete this method using switch expression
    // Return status message for HTTP codes:
    // 200: "OK", 201: "Created", 400: "Bad Request", 
    // 401: "Unauthorized", 404: "Not Found", 500: "Internal Server Error"
    // Others: "Unknown Status"
    public static String getHttpStatusMessage(int statusCode) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getHttpStatusMessage(200));  // Should print: OK
        System.out.println(getHttpStatusMessage(404));  // Should print: Not Found
        System.out.println(getHttpStatusMessage(500));  // Should print: Internal Server Error
    }
}
