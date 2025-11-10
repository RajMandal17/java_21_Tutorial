/**
 * Exercise 17: JSON Value Parser
 * Difficulty: Medium
 * 
 * Learn: Parse different value types from Object
 */
public class Exercise17 {
    
    // TODO: Complete this method using pattern matching
    // Parse value and return formatted string:
    // null -> "null"
    // Boolean -> "bool:" + value
    // Integer or Long -> "int:" + value
    // Double -> "float:" + value (rounded to 2 decimals)
    // String -> "str:" + value (in quotes)
    // Others -> "unknown:" + value
    public static String parseJsonValue(Object value) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(parseJsonValue(null));           // Should print: null
        System.out.println(parseJsonValue(true));           // Should print: bool:true
        System.out.println(parseJsonValue(42));             // Should print: int:42
        System.out.println(parseJsonValue(3.14159));        // Should print: float:3.14
        System.out.println(parseJsonValue("hello"));        // Should print: str:"hello"
    }
}
