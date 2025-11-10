/**
 * Exercise 23: JSON Parser with Pattern Matching
 * Difficulty: Hard
 * 
 * Learn: Parse and handle complex JSON-like structures
 */
import java.util.*;

public class Exercise23 {
    
    sealed interface JsonValue permits JsonString, JsonNumber, JsonBool, JsonNull, JsonArray, JsonObject {}
    record JsonString(String value) implements JsonValue {}
    record JsonNumber(double value) implements JsonValue {}
    record JsonBool(boolean value) implements JsonValue {}
    record JsonNull() implements JsonValue {}
    record JsonArray(List<JsonValue> values) implements JsonValue {}
    record JsonObject(Map<String, JsonValue> fields) implements JsonValue {}
    
    // TODO: Complete this method using pattern matching
    // Return formatted string representation:
    // JsonString -> "\"" + value + "\""
    // JsonNumber -> String.valueOf(value)
    // JsonBool -> String.valueOf(value)
    // JsonNull -> "null"
    // JsonArray -> "[" + comma-separated formatted values + "]"
    // JsonObject -> "{" + comma-separated "key": value pairs + "}"
    public static String formatJson(JsonValue json) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(formatJson(new JsonString("hello")));        
        // Should print: "hello"
        
        System.out.println(formatJson(new JsonNumber(42)));             
        // Should print: 42.0
        
        JsonArray arr = new JsonArray(List.of(new JsonNumber(1), new JsonNumber(2)));
        System.out.println(formatJson(arr));                            
        // Should print: [1.0, 2.0]
    }
}
