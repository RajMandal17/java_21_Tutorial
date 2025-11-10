/**
 * Exercise 18: Record Serialization
 * Difficulty: Medium
 * 
 * Task: Serialize and deserialize records.
 * 
 * Requirements:
 * 1. Create a Person record implementing Serializable
 * 2. Serialize to byte array
 * 3. Deserialize back to object
 * 4. Verify equality
 * 
 * Expected Output:
 * Original: Person[name=Alice, age=30]
 * Deserialized: Person[name=Alice, age=30]
 * Are they equal? true
 */
import java.io.*;

public class Exercise18 {
    // TODO: Define Person record implementing Serializable
    
    public static byte[] serialize(Object obj) throws IOException {
        // TODO: Serialize to byte array
        return new byte[0];
    }
    
    public static Object deserialize(byte[] data) throws IOException, ClassNotFoundException {
        // TODO: Deserialize from byte array
        return null;
    }
    
    public static void main(String[] args) throws Exception {
        // TODO: Create, serialize, and deserialize person
    }
}
